package com.acme.finance.leasing.rightofuse.proposal;

public record PercentAdaptiveRightOfUseQuotaAdjuster(double percent) implements AdaptiveRightOfUseQuotaStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveRightOfUseQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
