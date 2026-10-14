package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.Map;

public record SourceApprovalChainAdjustmentAdjuster(
        Map<String, Double> factors) implements ApprovalChainAdjustmentAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ApprovalChainAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
