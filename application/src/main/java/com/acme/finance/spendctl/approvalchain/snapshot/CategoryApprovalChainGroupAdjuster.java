package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.Map;

public record CategoryApprovalChainGroupAdjuster(Map<String, Double> factors) implements ApprovalChainGroupFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ApprovalChainGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
