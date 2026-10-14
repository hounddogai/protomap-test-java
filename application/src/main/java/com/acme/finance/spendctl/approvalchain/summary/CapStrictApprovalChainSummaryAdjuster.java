package com.acme.finance.spendctl.approvalchain.summary;

public record CapStrictApprovalChainSummaryAdjuster(double cap) implements StrictApprovalChainSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictApprovalChainSummary item, double value) {
        return Math.min(value, cap);
    }
}
