package com.acme.finance.closeops.periodclose.variance;

import java.util.Map;

public record SegmentPeriodCloseVarianceAdjuster(Map<String, Double> factors) implements PeriodCloseVarianceAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(PeriodCloseVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
