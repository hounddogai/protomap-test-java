package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainBudgetAdjuster(double step) implements ApprovalChainBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
