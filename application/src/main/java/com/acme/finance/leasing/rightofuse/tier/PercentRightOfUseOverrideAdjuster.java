package com.acme.finance.leasing.rightofuse.tier;

public record PercentRightOfUseOverrideAdjuster(double percent) implements RightOfUseOverrideModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
