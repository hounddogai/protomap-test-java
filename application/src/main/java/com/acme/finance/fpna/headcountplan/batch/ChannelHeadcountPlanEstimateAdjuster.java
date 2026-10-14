package com.acme.finance.fpna.headcountplan.batch;

import java.util.Map;

public record ChannelHeadcountPlanEstimateAdjuster(
        Map<String, Double> factors) implements HeadcountPlanEstimateModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(HeadcountPlanEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
