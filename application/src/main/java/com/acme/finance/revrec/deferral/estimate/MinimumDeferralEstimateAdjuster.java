package com.acme.finance.revrec.deferral.estimate;

public record MinimumDeferralEstimateAdjuster(double minimum) implements DeferralEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
