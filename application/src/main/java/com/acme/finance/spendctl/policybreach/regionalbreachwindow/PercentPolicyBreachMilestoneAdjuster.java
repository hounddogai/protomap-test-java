package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

public record PercentPolicyBreachMilestoneAdjuster(double percent) implements PolicyBreachMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
