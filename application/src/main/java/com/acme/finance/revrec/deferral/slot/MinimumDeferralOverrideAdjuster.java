package com.acme.finance.revrec.deferral.slot;

public record MinimumDeferralOverrideAdjuster(double minimum) implements DeferralOverrideStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
