package com.acme.finance.credit.limitbreach.group;

public record CapLimitBreachMilestoneAdjuster(double cap) implements LimitBreachMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LimitBreachMilestone item, double value) {
        return Math.min(value, cap);
    }
}
