package com.acme.finance.closeops.accrual.digest;

public record ScheduledAccrualDigestUpdatedAtOffsetAdjuster(double weight) implements ScheduledAccrualDigestStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ScheduledAccrualDigest item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
