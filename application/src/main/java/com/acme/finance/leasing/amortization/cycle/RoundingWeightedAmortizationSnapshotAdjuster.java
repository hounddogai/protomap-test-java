package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedAmortizationSnapshotAdjuster(
        double step) implements WeightedAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedAmortizationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
