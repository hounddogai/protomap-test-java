package com.acme.finance.spendctl.approvalchain.variance;

import java.util.Map;

public record RegionApprovalChainExceptionAdjuster(Map<String, Double> factors) implements ApprovalChainExceptionStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ApprovalChainException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
