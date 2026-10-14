package com.acme.finance.leasing.rightofuse.metric;

public record PercentRightOfUseBundleAdjuster(double percent) implements RightOfUseBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
