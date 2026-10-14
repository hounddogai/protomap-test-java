package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolAgreementAdjuster(double step) implements PoolAgreementStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
