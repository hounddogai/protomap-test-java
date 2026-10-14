package com.acme.finance.credit.rating.cycle;

public record MinimumScheduledRatingSummaryAdjuster(double minimum) implements ScheduledRatingSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledRatingSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
