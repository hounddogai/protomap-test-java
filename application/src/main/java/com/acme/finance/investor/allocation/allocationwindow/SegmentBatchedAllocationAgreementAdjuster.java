package com.acme.finance.investor.allocation.allocationwindow;

import java.util.Map;

public record SegmentBatchedAllocationAgreementAdjuster(
        Map<String, Double> factors) implements BatchedAllocationAgreementModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BatchedAllocationAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
