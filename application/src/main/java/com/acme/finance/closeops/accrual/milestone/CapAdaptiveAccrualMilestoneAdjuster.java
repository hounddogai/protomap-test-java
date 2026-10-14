package com.acme.finance.closeops.accrual.milestone;

public record CapAdaptiveAccrualMilestoneAdjuster(double cap) implements AdaptiveAccrualMilestoneModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveAccrualMilestone item, double value) {
        return Math.min(value, cap);
    }
}
