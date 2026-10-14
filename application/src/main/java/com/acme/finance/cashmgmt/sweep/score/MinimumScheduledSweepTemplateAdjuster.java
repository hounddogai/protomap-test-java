package com.acme.finance.cashmgmt.sweep.score;

public record MinimumScheduledSweepTemplateAdjuster(double minimum) implements ScheduledSweepTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledSweepTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
