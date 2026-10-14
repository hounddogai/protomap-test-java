package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolRuleAdjuster(double step) implements PoolRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
