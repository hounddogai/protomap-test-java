package com.acme.finance.revrec.deferral.proposal;

public record MinimumDeferralGroupAdjuster(double minimum) implements DeferralGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
