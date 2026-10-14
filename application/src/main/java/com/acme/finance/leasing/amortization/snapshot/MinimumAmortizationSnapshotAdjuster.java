package com.acme.finance.leasing.amortization.snapshot;

public record MinimumAmortizationSnapshotAdjuster(double minimum) implements AmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
