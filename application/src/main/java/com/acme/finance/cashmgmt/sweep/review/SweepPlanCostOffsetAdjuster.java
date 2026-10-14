package com.acme.finance.cashmgmt.sweep.review;

public record SweepPlanCostOffsetAdjuster(double weight) implements SweepPlanFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(SweepPlan item, double value) {
        return value + item.getCost() * weight;
    }
}
