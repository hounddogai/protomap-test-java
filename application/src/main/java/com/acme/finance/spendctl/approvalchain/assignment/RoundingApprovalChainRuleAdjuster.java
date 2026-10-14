package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainRuleAdjuster(double step) implements ApprovalChainRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
