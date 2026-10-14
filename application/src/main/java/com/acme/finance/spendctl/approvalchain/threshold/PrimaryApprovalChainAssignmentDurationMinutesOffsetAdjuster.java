package com.acme.finance.spendctl.approvalchain.threshold;

public record PrimaryApprovalChainAssignmentDurationMinutesOffsetAdjuster(
        double weight) implements PrimaryApprovalChainAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PrimaryApprovalChainAssignment item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
