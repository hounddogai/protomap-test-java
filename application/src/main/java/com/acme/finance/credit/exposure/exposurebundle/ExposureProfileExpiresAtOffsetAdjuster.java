package com.acme.finance.credit.exposure.exposurebundle;

public record ExposureProfileExpiresAtOffsetAdjuster(double weight) implements ExposureProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(ExposureProfile item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
