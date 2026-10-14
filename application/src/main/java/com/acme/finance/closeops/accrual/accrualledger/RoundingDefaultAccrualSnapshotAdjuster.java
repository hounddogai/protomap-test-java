package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultAccrualSnapshotAdjuster(double step) implements DefaultAccrualSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultAccrualSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
