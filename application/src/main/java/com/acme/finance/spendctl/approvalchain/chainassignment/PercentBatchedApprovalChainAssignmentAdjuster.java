package com.acme.finance.spendctl.approvalchain.chainassignment;

public record PercentBatchedApprovalChainAssignmentAdjuster(
        double percent) implements BatchedApprovalChainAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedApprovalChainAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
