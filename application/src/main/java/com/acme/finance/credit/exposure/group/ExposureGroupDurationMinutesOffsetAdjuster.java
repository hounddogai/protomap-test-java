package com.acme.finance.credit.exposure.group;

public record ExposureGroupDurationMinutesOffsetAdjuster(double weight) implements ExposureGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(ExposureGroup item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
