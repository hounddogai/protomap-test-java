package com.acme.finance.leasing.rightofuse.userollup;

public record PercentRightOfUseScoreAdjuster(double percent) implements RightOfUseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
