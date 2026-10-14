package com.acme.finance.leasing.rightofuse.userollup;

public record PercentManualRightOfUseRollupAdjuster(double percent) implements ManualRightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualRightOfUseRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
