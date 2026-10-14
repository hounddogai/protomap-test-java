package com.acme.finance.credit.exposure.exposuresnapshot;

public record PendingExposureTargetCreatedAtOffsetAdjuster(double weight) implements PendingExposureTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(PendingExposureTarget item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
