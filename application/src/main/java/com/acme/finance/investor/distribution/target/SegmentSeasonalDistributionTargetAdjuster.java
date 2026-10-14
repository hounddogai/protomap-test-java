package com.acme.finance.investor.distribution.target;

import java.util.Map;

public record SegmentSeasonalDistributionTargetAdjuster(
        Map<String, Double> factors) implements SeasonalDistributionTargetFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(SeasonalDistributionTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
