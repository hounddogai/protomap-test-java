package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

public record MinimumPolicyBreachMilestoneAdjuster(double minimum) implements PolicyBreachMilestoneStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
