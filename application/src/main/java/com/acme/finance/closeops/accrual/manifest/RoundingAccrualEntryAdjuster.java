package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualEntryAdjuster(double step) implements AccrualEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
