package com.acme.finance.closeops.periodclose.variance;

public record PercentPeriodCloseVarianceAdjuster(double percent) implements PeriodCloseVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
