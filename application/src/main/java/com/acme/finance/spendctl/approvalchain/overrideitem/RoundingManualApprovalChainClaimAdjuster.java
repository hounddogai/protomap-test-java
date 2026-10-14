package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualApprovalChainClaimAdjuster(double step) implements ManualApprovalChainClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualApprovalChainClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
