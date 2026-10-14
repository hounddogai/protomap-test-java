package com.acme.finance.spendctl.approvalchain.profile;

import java.util.Map;

public record LabelApprovalChainThresholdAdjuster(
        Map<String, Double> factors) implements ApprovalChainThresholdAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ApprovalChainThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
