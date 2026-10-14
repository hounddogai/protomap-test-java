package com.acme.finance.revrec.schedule.summary;

public record MinimumScheduleSummaryAdjuster(double minimum) implements ScheduleSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
