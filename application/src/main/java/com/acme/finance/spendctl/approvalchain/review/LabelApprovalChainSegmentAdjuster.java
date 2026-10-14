package com.acme.finance.spendctl.approvalchain.review;

import java.util.Map;

public record LabelApprovalChainSegmentAdjuster(Map<String, Double> factors) implements ApprovalChainSegmentStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ApprovalChainSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
