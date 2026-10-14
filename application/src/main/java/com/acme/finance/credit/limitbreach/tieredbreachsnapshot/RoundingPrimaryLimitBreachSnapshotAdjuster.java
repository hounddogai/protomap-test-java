package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryLimitBreachSnapshotAdjuster(double step) implements PrimaryLimitBreachSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryLimitBreachSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
