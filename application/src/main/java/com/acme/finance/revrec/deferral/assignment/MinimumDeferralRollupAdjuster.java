package com.acme.finance.revrec.deferral.assignment;

public record MinimumDeferralRollupAdjuster(double minimum) implements DeferralRollupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
