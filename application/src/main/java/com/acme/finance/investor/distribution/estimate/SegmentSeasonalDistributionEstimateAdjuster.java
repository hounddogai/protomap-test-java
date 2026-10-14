package com.acme.finance.investor.distribution.estimate;

import java.util.Map;

public record SegmentSeasonalDistributionEstimateAdjuster(
        Map<String, Double> factors) implements SeasonalDistributionEstimateModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(SeasonalDistributionEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
