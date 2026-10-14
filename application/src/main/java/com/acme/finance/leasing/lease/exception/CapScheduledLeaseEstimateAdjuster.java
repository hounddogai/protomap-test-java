package com.acme.finance.leasing.lease.exception;

public record CapScheduledLeaseEstimateAdjuster(double cap) implements ScheduledLeaseEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledLeaseEstimate item, double value) {
        return Math.min(value, cap);
    }
}
