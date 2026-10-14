package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.Map;

public record SegmentApprovalChainNoticeAdjuster(Map<String, Double> factors) implements ApprovalChainNoticeFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ApprovalChainNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
