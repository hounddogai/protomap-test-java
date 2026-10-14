package com.acme.finance.spendctl.approvalchain.recorditem;

public record CapAdaptiveApprovalChainAssignmentAdjuster(
        double cap) implements AdaptiveApprovalChainAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveApprovalChainAssignment item, double value) {
        return Math.min(value, cap);
    }
}
