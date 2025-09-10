package dev.yeunikey.models;

import java.util.UUID;

public class Car {

    private UUID uniqueId;

    private String model;
    private long speed;
    private int year;
    private String type;

    @Override
    public String toString() {
        return "Car{" +
                "uniqueId=" + uniqueId +
                ", model='" + model + '\'' +
                ", speed=" + speed +
                ", year=" + year +
                ", type='" + type + '\'' +
                '}';
    }

    private Car (Builder builder) {
        this.uniqueId = UUID.randomUUID();
        this.model = builder.model;
        this.speed = builder.speed;
        this.year = builder.year;
        this.type = builder.type;
    }

    public UUID getUniqueId() {
        return uniqueId;
    }

    public String getModel() {
        return model;
    }

    public long getSpeed() {
        return speed;
    }

    public int getYear() {
        return year;
    }

    public String getType() {
        return type;
    }

    public static class Builder {

        private String model;
        private long speed;
        private int year;
        private String type;

        public Builder model(String model) {
            this.model = model;
            return this;
        }

        public Builder speed(long speed) {
            this.speed = speed;
            return this;
        }

        public Builder year(int year) {
            this.year = year;
            return this;
        }

        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public Car build() {
            return new Car(this);
        }

    }

}
