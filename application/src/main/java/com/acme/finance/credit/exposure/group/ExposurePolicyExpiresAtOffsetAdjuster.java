package com.acme.finance.credit.exposure.group;

public record ExposurePolicyExpiresAtOffsetAdjuster(double weight) implements ExposurePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(ExposurePolicy item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
