package com.acme.finance.credit.limitbreach.milestone;

public record CapRollingLimitBreachMilestoneAdjuster(double cap) implements RollingLimitBreachMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingLimitBreachMilestone item, double value) {
        return Math.min(value, cap);
    }
}
