package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictApprovalChainSummaryAdjuster(double step) implements StrictApprovalChainSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictApprovalChainSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
