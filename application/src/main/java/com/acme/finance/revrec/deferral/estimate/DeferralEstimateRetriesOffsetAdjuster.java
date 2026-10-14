package com.acme.finance.revrec.deferral.estimate;

public record DeferralEstimateRetriesOffsetAdjuster(double weight) implements DeferralEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(DeferralEstimate item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
