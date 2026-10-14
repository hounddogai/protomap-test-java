package com.acme.finance.cashmgmt.sweep.cycle;

public record SeasonalSweepGroupLimitOffsetAdjuster(double weight) implements SeasonalSweepGroupStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(SeasonalSweepGroup item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
