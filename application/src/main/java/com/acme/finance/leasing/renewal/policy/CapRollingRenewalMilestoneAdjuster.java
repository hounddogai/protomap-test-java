package com.acme.finance.leasing.renewal.policy;

public record CapRollingRenewalMilestoneAdjuster(double cap) implements RollingRenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRenewalMilestone item, double value) {
        return Math.min(value, cap);
    }
}
