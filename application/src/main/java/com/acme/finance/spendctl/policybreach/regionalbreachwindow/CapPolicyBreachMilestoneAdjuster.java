package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

public record CapPolicyBreachMilestoneAdjuster(double cap) implements PolicyBreachMilestoneStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PolicyBreachMilestone item, double value) {
        return Math.min(value, cap);
    }
}
