package com.acme.finance.closeops.periodclose.rollup;

public record CapPeriodCloseRollupAdjuster(double cap) implements PeriodCloseRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseRollup item, double value) {
        return Math.min(value, cap);
    }
}
