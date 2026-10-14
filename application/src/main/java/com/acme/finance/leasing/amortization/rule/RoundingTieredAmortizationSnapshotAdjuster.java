package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredAmortizationSnapshotAdjuster(double step) implements TieredAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredAmortizationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
