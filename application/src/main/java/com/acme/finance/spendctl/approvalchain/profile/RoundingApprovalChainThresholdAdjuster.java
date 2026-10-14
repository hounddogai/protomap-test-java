package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainThresholdAdjuster(double step) implements ApprovalChainThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
