package com.acme.finance.spendctl.approvalchain.chainassignment;

public record CapApprovalChainOverrideAdjuster(double cap) implements ApprovalChainOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainOverride item, double value) {
        return Math.min(value, cap);
    }
}
