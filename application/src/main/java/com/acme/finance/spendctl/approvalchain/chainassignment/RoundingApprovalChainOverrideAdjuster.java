package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainOverrideAdjuster(double step) implements ApprovalChainOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
