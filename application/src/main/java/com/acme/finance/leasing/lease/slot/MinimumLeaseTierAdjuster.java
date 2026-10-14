package com.acme.finance.leasing.lease.slot;

public record MinimumLeaseTierAdjuster(double minimum) implements LeaseTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
