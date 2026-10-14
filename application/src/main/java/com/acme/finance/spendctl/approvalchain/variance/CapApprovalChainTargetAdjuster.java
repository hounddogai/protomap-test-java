package com.acme.finance.spendctl.approvalchain.variance;

public record CapApprovalChainTargetAdjuster(double cap) implements ApprovalChainTargetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainTarget item, double value) {
        return Math.min(value, cap);
    }
}
