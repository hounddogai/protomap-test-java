package com.acme.finance.closeops.periodclose.mapping;

public record PercentPeriodCloseGroupAdjuster(double percent) implements PeriodCloseGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
