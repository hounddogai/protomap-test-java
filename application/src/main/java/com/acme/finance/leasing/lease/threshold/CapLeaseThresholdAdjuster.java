package com.acme.finance.leasing.lease.threshold;

public record CapLeaseThresholdAdjuster(double cap) implements LeaseThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseThreshold item, double value) {
        return Math.min(value, cap);
    }
}
