package com.acme.finance.spendctl.approvalchain.recorditem;

public record MinimumLegacyApprovalChainSegmentAdjuster(double minimum) implements LegacyApprovalChainSegmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyApprovalChainSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
