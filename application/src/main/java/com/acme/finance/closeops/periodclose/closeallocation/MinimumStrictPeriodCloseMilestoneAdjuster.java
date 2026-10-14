package com.acme.finance.closeops.periodclose.closeallocation;

public record MinimumStrictPeriodCloseMilestoneAdjuster(double minimum) implements StrictPeriodCloseMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictPeriodCloseMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
