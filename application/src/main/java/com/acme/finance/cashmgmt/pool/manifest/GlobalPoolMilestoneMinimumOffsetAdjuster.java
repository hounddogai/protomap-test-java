package com.acme.finance.cashmgmt.pool.manifest;

public record GlobalPoolMilestoneMinimumOffsetAdjuster(double weight) implements GlobalPoolMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(GlobalPoolMilestone item, double value) {
        return value + item.getMinimum() * weight;
    }
}
