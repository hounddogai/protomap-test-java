package com.acme.finance.cashmgmt.sweep.profile;

public record SweepCycleExpiresAtOffsetAdjuster(double weight) implements SweepCycleModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(SweepCycle item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
