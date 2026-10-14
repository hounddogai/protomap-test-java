package com.acme.finance.closeops.periodclose.closerule;

public record PercentPeriodCloseThresholdAdjuster(double percent) implements PeriodCloseThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
