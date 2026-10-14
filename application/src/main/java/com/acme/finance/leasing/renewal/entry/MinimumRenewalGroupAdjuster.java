package com.acme.finance.leasing.renewal.entry;

public record MinimumRenewalGroupAdjuster(double minimum) implements RenewalGroupAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
