package com.acme.finance.leasing.lease.manifest;

public record PercentTieredLeaseEstimateAdjuster(double percent) implements TieredLeaseEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredLeaseEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
