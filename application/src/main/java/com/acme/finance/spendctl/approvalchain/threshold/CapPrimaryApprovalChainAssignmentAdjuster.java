package com.acme.finance.spendctl.approvalchain.threshold;

public record CapPrimaryApprovalChainAssignmentAdjuster(double cap) implements PrimaryApprovalChainAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryApprovalChainAssignment item, double value) {
        return Math.min(value, cap);
    }
}
