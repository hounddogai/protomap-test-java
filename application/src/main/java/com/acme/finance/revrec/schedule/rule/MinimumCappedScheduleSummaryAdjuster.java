package com.acme.finance.revrec.schedule.rule;

public record MinimumCappedScheduleSummaryAdjuster(double minimum) implements CappedScheduleSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedScheduleSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
