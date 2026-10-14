package com.acme.finance.credit.limitbreach.group;

public record MinimumLimitBreachMilestoneAdjuster(double minimum) implements LimitBreachMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
