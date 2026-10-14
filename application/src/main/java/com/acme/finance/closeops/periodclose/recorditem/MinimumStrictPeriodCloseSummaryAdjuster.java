package com.acme.finance.closeops.periodclose.recorditem;

public record MinimumStrictPeriodCloseSummaryAdjuster(double minimum) implements StrictPeriodCloseSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictPeriodCloseSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
