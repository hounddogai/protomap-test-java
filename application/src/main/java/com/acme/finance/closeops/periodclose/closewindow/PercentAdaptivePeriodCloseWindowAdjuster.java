package com.acme.finance.closeops.periodclose.closewindow;

public record PercentAdaptivePeriodCloseWindowAdjuster(double percent) implements AdaptivePeriodCloseWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptivePeriodCloseWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
