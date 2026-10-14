package com.acme.finance.revrec.schedule.item;

public record MinimumTieredScheduleMilestoneAdjuster(double minimum) implements TieredScheduleMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredScheduleMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
