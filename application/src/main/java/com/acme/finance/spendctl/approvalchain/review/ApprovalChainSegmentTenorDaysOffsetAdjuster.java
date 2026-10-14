package com.acme.finance.spendctl.approvalchain.review;

public record ApprovalChainSegmentTenorDaysOffsetAdjuster(double weight) implements ApprovalChainSegmentStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainSegment item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
