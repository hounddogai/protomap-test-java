package com.acme.finance.taxops.filing.variance;

import java.util.Map;

public record SegmentBatchedFilingBaselineAdjuster(Map<String, Double> factors) implements BatchedFilingBaselineFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BatchedFilingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
