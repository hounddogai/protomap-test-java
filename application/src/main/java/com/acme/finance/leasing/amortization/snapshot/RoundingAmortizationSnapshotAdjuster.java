package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationSnapshotAdjuster(double step) implements AmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
