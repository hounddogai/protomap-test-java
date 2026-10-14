package com.acme.finance.revrec.deferral.assignment;

public record CapScheduledDeferralAssignmentAdjuster(double cap) implements ScheduledDeferralAssignmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledDeferralAssignment item, double value) {
        return Math.min(value, cap);
    }
}
