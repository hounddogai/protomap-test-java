package com.acme.finance.leasing.lease.plan;

public record PercentLeaseEstimateAdjuster(double percent) implements LeaseEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
