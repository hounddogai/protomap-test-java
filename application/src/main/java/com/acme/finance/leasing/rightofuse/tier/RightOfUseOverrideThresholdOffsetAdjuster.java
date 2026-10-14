package com.acme.finance.leasing.rightofuse.tier;

public record RightOfUseOverrideThresholdOffsetAdjuster(double weight) implements RightOfUseOverrideModifier {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(RightOfUseOverride item, double value) {
        return value + item.getThreshold() * weight;
    }
}
