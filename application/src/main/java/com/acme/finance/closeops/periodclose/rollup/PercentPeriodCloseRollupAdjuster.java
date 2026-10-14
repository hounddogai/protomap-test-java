package com.acme.finance.closeops.periodclose.rollup;

public record PercentPeriodCloseRollupAdjuster(double percent) implements PeriodCloseRollupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
