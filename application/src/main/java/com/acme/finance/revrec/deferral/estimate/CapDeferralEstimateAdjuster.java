package com.acme.finance.revrec.deferral.estimate;

public record CapDeferralEstimateAdjuster(double cap) implements DeferralEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DeferralEstimate item, double value) {
        return Math.min(value, cap);
    }
}
