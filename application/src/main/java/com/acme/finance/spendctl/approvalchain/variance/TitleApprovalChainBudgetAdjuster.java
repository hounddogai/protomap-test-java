package com.acme.finance.spendctl.approvalchain.variance;

import java.util.Map;

public record TitleApprovalChainBudgetAdjuster(Map<String, Double> factors) implements ApprovalChainBudgetFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ApprovalChainBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
