package com.acme.finance.cashmgmt.cashposition.segment;

public record PercentScheduledCashPositionBundleAdjuster(double percent) implements ScheduledCashPositionBundleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledCashPositionBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
