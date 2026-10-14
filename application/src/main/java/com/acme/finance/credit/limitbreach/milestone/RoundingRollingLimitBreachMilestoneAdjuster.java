package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingLimitBreachMilestoneAdjuster(double step) implements RollingLimitBreachMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingLimitBreachMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
