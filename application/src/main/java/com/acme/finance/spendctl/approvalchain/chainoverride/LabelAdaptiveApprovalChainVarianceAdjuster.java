package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.Map;

public record LabelAdaptiveApprovalChainVarianceAdjuster(
        Map<String, Double> factors) implements AdaptiveApprovalChainVarianceAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveApprovalChainVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
