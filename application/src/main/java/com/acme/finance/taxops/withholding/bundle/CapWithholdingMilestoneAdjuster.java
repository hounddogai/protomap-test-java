package com.acme.finance.taxops.withholding.bundle;

public record CapWithholdingMilestoneAdjuster(double cap) implements WithholdingMilestoneStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingMilestone item, double value) {
        return Math.min(value, cap);
    }
}
