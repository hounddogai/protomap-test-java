package com.acme.finance.leasing.rightofuse.userollup;

public record PercentRightOfUseQuotaAdjuster(double percent) implements RightOfUseQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
