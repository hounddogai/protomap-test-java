package com.acme.finance.spendctl.approvalchain.review;

public record MinimumApprovalChainSegmentAdjuster(double minimum) implements ApprovalChainSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
