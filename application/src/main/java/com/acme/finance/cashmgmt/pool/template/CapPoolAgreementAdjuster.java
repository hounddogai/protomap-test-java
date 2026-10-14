package com.acme.finance.cashmgmt.pool.template;

public record CapPoolAgreementAdjuster(double cap) implements PoolAgreementStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolAgreement item, double value) {
        return Math.min(value, cap);
    }
}
