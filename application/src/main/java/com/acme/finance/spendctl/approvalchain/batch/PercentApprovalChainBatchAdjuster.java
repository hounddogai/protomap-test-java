package com.acme.finance.spendctl.approvalchain.batch;

public record PercentApprovalChainBatchAdjuster(double percent) implements ApprovalChainBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
