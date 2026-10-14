package com.acme.finance.revrec.deferral.tier;

public record ScheduledDeferralAdjustmentRevisionOffsetAdjuster(
        double weight) implements ScheduledDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ScheduledDeferralAdjustment item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
