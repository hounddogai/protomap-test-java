package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolAssignmentAdjuster(double step) implements PoolAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
