package com.acme.finance.spendctl.approvalchain.recorditem;

public record ApprovalChainPlanAttemptsOffsetAdjuster(double weight) implements ApprovalChainPlanModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainPlan item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
