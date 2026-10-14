package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolPreferenceAdjuster(double step) implements PoolPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
