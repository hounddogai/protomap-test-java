package com.acme.finance.spendctl.approvalchain.chainassignment;

public record BatchedApprovalChainAssignmentDurationMinutesOffsetAdjuster(
        double weight) implements BatchedApprovalChainAssignmentStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(BatchedApprovalChainAssignment item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
