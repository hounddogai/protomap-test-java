package com.acme.finance.leasing.amortization.cycle;

public record MinimumWeightedAmortizationSnapshotAdjuster(
        double minimum) implements WeightedAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedAmortizationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
