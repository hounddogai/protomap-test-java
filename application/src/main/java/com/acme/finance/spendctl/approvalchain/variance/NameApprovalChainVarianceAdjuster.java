package com.acme.finance.spendctl.approvalchain.variance;

import java.util.Map;

public record NameApprovalChainVarianceAdjuster(Map<String, Double> factors) implements ApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ApprovalChainVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
