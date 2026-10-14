package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainExceptionAdjuster(double step) implements ApprovalChainExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
