package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualWindowAdjuster(double step) implements AccrualWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
