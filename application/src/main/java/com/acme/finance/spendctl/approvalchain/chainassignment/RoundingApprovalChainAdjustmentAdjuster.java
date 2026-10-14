package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainAdjustmentAdjuster(double step) implements ApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
