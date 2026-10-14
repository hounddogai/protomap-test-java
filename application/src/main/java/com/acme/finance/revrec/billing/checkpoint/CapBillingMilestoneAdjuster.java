package com.acme.finance.revrec.billing.checkpoint;

public record CapBillingMilestoneAdjuster(double cap) implements BillingMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingMilestone item, double value) {
        return Math.min(value, cap);
    }
}
