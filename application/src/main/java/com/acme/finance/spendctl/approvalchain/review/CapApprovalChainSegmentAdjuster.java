package com.acme.finance.spendctl.approvalchain.review;

public record CapApprovalChainSegmentAdjuster(double cap) implements ApprovalChainSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainSegment item, double value) {
        return Math.min(value, cap);
    }
}
