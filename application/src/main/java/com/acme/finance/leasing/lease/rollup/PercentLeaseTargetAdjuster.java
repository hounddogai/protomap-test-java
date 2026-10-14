package com.acme.finance.leasing.lease.rollup;

public record PercentLeaseTargetAdjuster(double percent) implements LeaseTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LeaseTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
