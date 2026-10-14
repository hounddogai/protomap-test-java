package com.acme.finance.leasing.renewal.draft;

public record MinimumRenewalTargetAdjuster(double minimum) implements RenewalTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
