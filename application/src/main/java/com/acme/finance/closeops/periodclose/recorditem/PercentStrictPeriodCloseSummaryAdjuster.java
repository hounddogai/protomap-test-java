package com.acme.finance.closeops.periodclose.recorditem;

public record PercentStrictPeriodCloseSummaryAdjuster(double percent) implements StrictPeriodCloseSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictPeriodCloseSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
