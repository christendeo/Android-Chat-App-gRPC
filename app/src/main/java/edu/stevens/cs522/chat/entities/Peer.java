package edu.stevens.cs522.chat.entities;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.time.Instant;

/**
 * Created by dduggan.
 */
/*
 * TODO annotate as entity object
 *
 * Since foreign keys refere
 */
@Entity(

        // Unique name
        indices = {@Index(
                value = {"name"}, unique = true
        )}
)
public class Peer implements Parcelable {

    // TODO
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String name;

    public Instant timestamp;

    // Where we heard from them
    public Double latitude;

    public Double longitude;

    @Override
    public String toString() {
        return name;
    }

    public Peer() {
    }

    public Peer(Parcel in) {
        // TODO
        id = in.readLong();
        name = in.readString();

        // Check for nulls first
        String readTimestamp = in.readString();
        if (readTimestamp == null) {
            timestamp = null;
        } else {
            timestamp = TimestampConverter.deserialize(readTimestamp);
        }

        byte readLatitude = in.readByte();
        if (readLatitude == 0) {
            latitude = null;
        } else {
            latitude = in.readDouble();
        }

        byte readLongitude = in.readByte();
        if (readLongitude == 0) {
            longitude = null;
        } else {
            longitude = in.readDouble();
        }
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        // TODO
        out.writeLong(id);
        out.writeString(name);

        // Again, check for nulls
        if (timestamp == null) {
            out.writeString(null);
        } else {
            out.writeString(TimestampConverter.serialize(timestamp));
        }

        if (latitude == null) {
            out.writeByte((byte) 0);
        } else {
            out.writeByte((byte) 1);
            out.writeDouble(latitude);
        }

        if (longitude == null) {
            out.writeByte((byte) 0);
        } else {
            out.writeByte((byte) 1);
            out.writeDouble(longitude);
        }
    }

    public static final Creator<Peer> CREATOR = new Creator<Peer>() {

        @Override
        public Peer createFromParcel(Parcel source) {
            // TODO
            return new Peer(source);
        }

        @Override
        public Peer[] newArray(int size) {
            // TODO
            return new Peer[size];
        }

    };
}
