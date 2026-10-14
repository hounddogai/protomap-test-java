package com.acme.finance.cashmgmt.pool.template;

public record PercentPoolAgreementAdjuster(double percent) implements PoolAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
