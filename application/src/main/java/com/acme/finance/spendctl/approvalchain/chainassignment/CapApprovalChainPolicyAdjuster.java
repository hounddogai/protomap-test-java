package com.acme.finance.spendctl.approvalchain.chainassignment;

public record CapApprovalChainPolicyAdjuster(double cap) implements ApprovalChainPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainPolicy item, double value) {
        return Math.min(value, cap);
    }
}
