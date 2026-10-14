package com.acme.finance.regreport.filing.profile;

public record FilingProfileDurationMinutesOffsetAdjuster(double weight) implements FilingProfileStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(FilingProfile item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
