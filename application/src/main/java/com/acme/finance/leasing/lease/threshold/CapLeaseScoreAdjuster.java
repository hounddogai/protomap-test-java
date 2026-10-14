package com.acme.finance.leasing.lease.threshold;

public record CapLeaseScoreAdjuster(double cap) implements LeaseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseScore item, double value) {
        return Math.min(value, cap);
    }
}
