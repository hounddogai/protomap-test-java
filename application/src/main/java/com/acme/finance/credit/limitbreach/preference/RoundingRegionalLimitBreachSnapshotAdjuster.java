package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalLimitBreachSnapshotAdjuster(double step) implements RegionalLimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalLimitBreachSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
