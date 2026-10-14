package com.acme.finance.spendctl.approvalchain.recorditem;

public record PercentLegacyApprovalChainSegmentAdjuster(double percent) implements LegacyApprovalChainSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyApprovalChainSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
