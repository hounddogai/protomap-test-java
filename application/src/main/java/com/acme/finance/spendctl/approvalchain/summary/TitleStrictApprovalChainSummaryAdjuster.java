package com.acme.finance.spendctl.approvalchain.summary;

import java.util.Map;

public record TitleStrictApprovalChainSummaryAdjuster(
        Map<String, Double> factors) implements StrictApprovalChainSummaryStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(StrictApprovalChainSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
