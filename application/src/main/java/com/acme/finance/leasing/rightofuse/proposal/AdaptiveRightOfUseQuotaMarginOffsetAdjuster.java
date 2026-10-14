package com.acme.finance.leasing.rightofuse.proposal;

public record AdaptiveRightOfUseQuotaMarginOffsetAdjuster(double weight) implements AdaptiveRightOfUseQuotaStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(AdaptiveRightOfUseQuota item, double value) {
        return value + item.getMargin() * weight;
    }
}
