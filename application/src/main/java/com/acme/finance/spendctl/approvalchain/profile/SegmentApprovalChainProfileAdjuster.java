package com.acme.finance.spendctl.approvalchain.profile;

import java.util.Map;

public record SegmentApprovalChainProfileAdjuster(Map<String, Double> factors) implements ApprovalChainProfileStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ApprovalChainProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
