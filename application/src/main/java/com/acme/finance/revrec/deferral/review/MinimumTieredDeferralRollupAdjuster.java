package com.acme.finance.revrec.deferral.review;

public record MinimumTieredDeferralRollupAdjuster(double minimum) implements TieredDeferralRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredDeferralRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
