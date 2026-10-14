package com.acme.finance.credit.creditline.assignment;

public record MinimumLegacyCreditLineSnapshotAdjuster(double minimum) implements LegacyCreditLineSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCreditLineSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
