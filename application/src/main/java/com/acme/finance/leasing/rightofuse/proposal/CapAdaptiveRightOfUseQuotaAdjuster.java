package com.acme.finance.leasing.rightofuse.proposal;

public record CapAdaptiveRightOfUseQuotaAdjuster(double cap) implements AdaptiveRightOfUseQuotaStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveRightOfUseQuota item, double value) {
        return Math.min(value, cap);
    }
}
