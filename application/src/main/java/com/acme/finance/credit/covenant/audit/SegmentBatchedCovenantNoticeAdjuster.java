package com.acme.finance.credit.covenant.audit;

import java.util.Map;

public record SegmentBatchedCovenantNoticeAdjuster(Map<String, Double> factors) implements BatchedCovenantNoticeStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BatchedCovenantNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
