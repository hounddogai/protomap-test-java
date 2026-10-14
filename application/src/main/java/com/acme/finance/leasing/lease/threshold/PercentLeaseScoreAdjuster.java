package com.acme.finance.leasing.lease.threshold;

public record PercentLeaseScoreAdjuster(double percent) implements LeaseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
