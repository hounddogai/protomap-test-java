package com.acme.finance.cashmgmt.sweep.overrideitem;

public record SweepOverrideThresholdOffsetAdjuster(double weight) implements SweepOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(SweepOverride item, double value) {
        return value + item.getThreshold() * weight;
    }
}
