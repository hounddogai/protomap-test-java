package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainRecordAdjuster(double step) implements ApprovalChainRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
