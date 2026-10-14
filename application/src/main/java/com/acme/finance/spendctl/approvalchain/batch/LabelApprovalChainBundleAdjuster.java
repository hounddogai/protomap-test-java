package com.acme.finance.spendctl.approvalchain.batch;

import java.util.Map;

public record LabelApprovalChainBundleAdjuster(Map<String, Double> factors) implements ApprovalChainBundleAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ApprovalChainBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
