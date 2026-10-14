package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalApprovalChainAdjustmentAdjuster(
        double step) implements GlobalApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalApprovalChainAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
