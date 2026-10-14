package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainBatchAdjuster(double step) implements ApprovalChainBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
