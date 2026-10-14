package com.acme.finance.credit.limitbreach.milestone;

public record PercentRollingLimitBreachMilestoneAdjuster(
        double percent) implements RollingLimitBreachMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingLimitBreachMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
