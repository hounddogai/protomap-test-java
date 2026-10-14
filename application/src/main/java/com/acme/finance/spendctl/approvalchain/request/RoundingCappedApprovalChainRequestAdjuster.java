package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedApprovalChainRequestAdjuster(double step) implements CappedApprovalChainRequestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedApprovalChainRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
