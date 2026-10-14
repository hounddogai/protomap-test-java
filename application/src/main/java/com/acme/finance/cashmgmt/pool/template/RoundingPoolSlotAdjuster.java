package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolSlotAdjuster(double step) implements PoolSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
