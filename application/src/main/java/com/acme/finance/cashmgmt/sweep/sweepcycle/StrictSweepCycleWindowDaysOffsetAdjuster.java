package com.acme.finance.cashmgmt.sweep.sweepcycle;

public record StrictSweepCycleWindowDaysOffsetAdjuster(double weight) implements StrictSweepCycleStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(StrictSweepCycle item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
