package com.acme.finance.cashmgmt.sweep.profile;

public record PercentSweepCycleAdjuster(double percent) implements SweepCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
