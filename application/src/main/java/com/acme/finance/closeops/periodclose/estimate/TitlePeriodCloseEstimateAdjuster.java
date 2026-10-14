package com.acme.finance.closeops.periodclose.estimate;

import java.util.Map;

public record TitlePeriodCloseEstimateAdjuster(Map<String, Double> factors) implements PeriodCloseEstimateFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PeriodCloseEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
