package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.Map;

public record ChannelTieredSweepReviewAdjuster(Map<String, Double> factors) implements TieredSweepReviewModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(TieredSweepReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
