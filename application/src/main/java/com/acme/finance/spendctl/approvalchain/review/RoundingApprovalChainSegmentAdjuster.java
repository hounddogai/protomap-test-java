package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainSegmentAdjuster(double step) implements ApprovalChainSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
