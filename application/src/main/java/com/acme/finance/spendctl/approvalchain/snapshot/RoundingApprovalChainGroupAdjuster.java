package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainGroupAdjuster(double step) implements ApprovalChainGroupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
