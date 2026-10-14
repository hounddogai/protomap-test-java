package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolMappingAdjuster(double step) implements PoolMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
