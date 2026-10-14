package com.acme.finance.revrec.deferral.assignment;

public record MinimumDeferralScoreAdjuster(double minimum) implements DeferralScoreStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DeferralScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
