package com.acme.finance.spendctl.approvalchain.threshold;

public record PercentPrimaryApprovalChainAssignmentAdjuster(
        double percent) implements PrimaryApprovalChainAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryApprovalChainAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
