package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.Map;

public record CategoryLegacyApprovalChainSegmentAdjuster(
        Map<String, Double> factors) implements LegacyApprovalChainSegmentFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(LegacyApprovalChainSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
