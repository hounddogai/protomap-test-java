package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.Map;

public record UnitApprovalChainTierAdjuster(Map<String, Double> factors) implements ApprovalChainTierFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ApprovalChainTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
