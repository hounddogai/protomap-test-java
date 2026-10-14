package com.acme.finance.cashmgmt.pool.budget;

public record PoolAssignmentMarginOffsetAdjuster(double weight) implements PoolAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(PoolAssignment item, double value) {
        return value + item.getMargin() * weight;
    }
}
