package com.acme.finance.leasing.rightofuse.request;

public record PercentRollingRightOfUseRecordAdjuster(double percent) implements RollingRightOfUseRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingRightOfUseRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
