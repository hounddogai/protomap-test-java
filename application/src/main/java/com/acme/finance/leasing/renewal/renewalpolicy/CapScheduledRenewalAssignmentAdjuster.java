package com.acme.finance.leasing.renewal.renewalpolicy;

public record CapScheduledRenewalAssignmentAdjuster(double cap) implements ScheduledRenewalAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledRenewalAssignment item, double value) {
        return Math.min(value, cap);
    }
}
