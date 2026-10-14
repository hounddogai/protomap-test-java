package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyCreditLineSnapshotAdjuster(double step) implements LegacyCreditLineSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyCreditLineSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
