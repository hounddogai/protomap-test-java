package com.acme.finance.leasing.lease.leasethreshold;

public record LeaseRequestPrincipalOffsetAdjuster(double weight) implements LeaseRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(LeaseRequest item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
