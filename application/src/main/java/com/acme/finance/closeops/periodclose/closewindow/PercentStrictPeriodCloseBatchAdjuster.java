package com.acme.finance.closeops.periodclose.closewindow;

public record PercentStrictPeriodCloseBatchAdjuster(double percent) implements StrictPeriodCloseBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictPeriodCloseBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
