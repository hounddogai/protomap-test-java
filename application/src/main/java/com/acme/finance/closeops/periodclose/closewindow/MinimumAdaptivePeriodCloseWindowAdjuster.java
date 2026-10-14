package com.acme.finance.closeops.periodclose.closewindow;

public record MinimumAdaptivePeriodCloseWindowAdjuster(double minimum) implements AdaptivePeriodCloseWindowModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptivePeriodCloseWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
