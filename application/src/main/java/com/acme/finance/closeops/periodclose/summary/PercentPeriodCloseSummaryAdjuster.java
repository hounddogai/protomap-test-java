package com.acme.finance.closeops.periodclose.summary;

public record PercentPeriodCloseSummaryAdjuster(double percent) implements PeriodCloseSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
