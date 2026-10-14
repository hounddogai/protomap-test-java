package com.acme.finance.revrec.deferral.review;

public record MinimumPrimaryDeferralTierAdjuster(double minimum) implements PrimaryDeferralTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryDeferralTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
