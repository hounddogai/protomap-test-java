package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultApprovalChainProfileAdjuster(double step) implements DefaultApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultApprovalChainProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
