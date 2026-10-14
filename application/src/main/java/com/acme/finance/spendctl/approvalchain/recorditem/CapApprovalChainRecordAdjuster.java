package com.acme.finance.spendctl.approvalchain.recorditem;

public record CapApprovalChainRecordAdjuster(double cap) implements ApprovalChainRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainRecord item, double value) {
        return Math.min(value, cap);
    }
}
