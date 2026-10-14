package com.acme.finance.closeops.periodclose.rollup;

public record PeriodCloseRollupMaximumOffsetAdjuster(double weight) implements PeriodCloseRollupFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseRollup item, double value) {
        return value + item.getMaximum() * weight;
    }
}
