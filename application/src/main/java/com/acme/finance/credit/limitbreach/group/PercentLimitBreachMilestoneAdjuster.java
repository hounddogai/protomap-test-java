package com.acme.finance.credit.limitbreach.group;

public record PercentLimitBreachMilestoneAdjuster(double percent) implements LimitBreachMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
