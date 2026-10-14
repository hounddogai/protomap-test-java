package com.acme.finance.revrec.deferral.review;

public record PrimaryDeferralTierBatchSizeOffsetAdjuster(double weight) implements PrimaryDeferralTierStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PrimaryDeferralTier item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
