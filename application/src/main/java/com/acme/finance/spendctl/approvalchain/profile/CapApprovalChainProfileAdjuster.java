package com.acme.finance.spendctl.approvalchain.profile;

public record CapApprovalChainProfileAdjuster(double cap) implements ApprovalChainProfileStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainProfile item, double value) {
        return Math.min(value, cap);
    }
}
