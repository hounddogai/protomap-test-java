package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.Map;

public record TitleApprovalChainRuleAdjuster(Map<String, Double> factors) implements ApprovalChainRuleFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ApprovalChainRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
