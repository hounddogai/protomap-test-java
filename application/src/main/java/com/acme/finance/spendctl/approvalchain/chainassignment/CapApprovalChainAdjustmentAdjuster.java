package com.acme.finance.spendctl.approvalchain.chainassignment;

public record CapApprovalChainAdjustmentAdjuster(double cap) implements ApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
