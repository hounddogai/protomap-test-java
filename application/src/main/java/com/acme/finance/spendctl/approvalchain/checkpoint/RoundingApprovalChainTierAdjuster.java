package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainTierAdjuster(double step) implements ApprovalChainTierFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
