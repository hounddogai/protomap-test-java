package com.acme.finance.revrec.schedule.rule;

public record MinimumScheduleTierAdjuster(double minimum) implements ScheduleTierStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
