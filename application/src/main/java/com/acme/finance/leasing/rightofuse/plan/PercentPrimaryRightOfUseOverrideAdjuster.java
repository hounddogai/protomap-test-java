package com.acme.finance.leasing.rightofuse.plan;

public record PercentPrimaryRightOfUseOverrideAdjuster(double percent) implements PrimaryRightOfUseOverrideStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryRightOfUseOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
