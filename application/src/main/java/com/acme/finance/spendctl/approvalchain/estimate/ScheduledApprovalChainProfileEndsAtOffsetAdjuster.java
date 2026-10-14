package com.acme.finance.spendctl.approvalchain.estimate;

public record ScheduledApprovalChainProfileEndsAtOffsetAdjuster(
        double weight) implements ScheduledApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(ScheduledApprovalChainProfile item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
