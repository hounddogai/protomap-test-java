package com.acme.finance.spendctl.approvalchain.assignment;

public record CapApprovalChainSummaryAdjuster(double cap) implements ApprovalChainSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainSummary item, double value) {
        return Math.min(value, cap);
    }
}
