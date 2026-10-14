package com.acme.finance.cashmgmt.pool.template;

public record MinimumPoolAgreementAdjuster(double minimum) implements PoolAgreementStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
