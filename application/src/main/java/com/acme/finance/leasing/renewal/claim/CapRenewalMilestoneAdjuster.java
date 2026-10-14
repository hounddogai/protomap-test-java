package com.acme.finance.leasing.renewal.claim;

public record CapRenewalMilestoneAdjuster(double cap) implements RenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RenewalMilestone item, double value) {
        return Math.min(value, cap);
    }
}
