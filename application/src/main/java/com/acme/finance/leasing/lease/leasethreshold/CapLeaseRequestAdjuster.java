package com.acme.finance.leasing.lease.leasethreshold;

public record CapLeaseRequestAdjuster(double cap) implements LeaseRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseRequest item, double value) {
        return Math.min(value, cap);
    }
}
