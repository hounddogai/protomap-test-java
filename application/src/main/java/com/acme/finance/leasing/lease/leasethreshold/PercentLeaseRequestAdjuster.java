package com.acme.finance.leasing.lease.leasethreshold;

public record PercentLeaseRequestAdjuster(double percent) implements LeaseRequestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
