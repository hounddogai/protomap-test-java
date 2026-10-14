package com.acme.finance.credit.exposure.overrideitem;

public record PendingExposureRollupAttemptsOffsetAdjuster(double weight) implements PendingExposureRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PendingExposureRollup item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
