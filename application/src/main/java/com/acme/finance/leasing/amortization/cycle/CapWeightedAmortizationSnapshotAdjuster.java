package com.acme.finance.leasing.amortization.cycle;

public record CapWeightedAmortizationSnapshotAdjuster(double cap) implements WeightedAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedAmortizationSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
