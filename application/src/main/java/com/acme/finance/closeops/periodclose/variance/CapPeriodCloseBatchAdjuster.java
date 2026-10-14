package com.acme.finance.closeops.periodclose.variance;

public record CapPeriodCloseBatchAdjuster(double cap) implements PeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseBatch item, double value) {
        return Math.min(value, cap);
    }
}
