package com.acme.finance.spendctl.approvalchain.assignment;

public record CapApprovalChainRuleAdjuster(double cap) implements ApprovalChainRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainRule item, double value) {
        return Math.min(value, cap);
    }
}
