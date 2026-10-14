package com.acme.finance.leasing.lease.baseline;

public record PercentLeaseBaselineAdjuster(double percent) implements LeaseBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
