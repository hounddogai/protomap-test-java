package com.acme.finance.spendctl.approvalchain.batch;

public record CapApprovalChainBatchAdjuster(double cap) implements ApprovalChainBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainBatch item, double value) {
        return Math.min(value, cap);
    }
}
