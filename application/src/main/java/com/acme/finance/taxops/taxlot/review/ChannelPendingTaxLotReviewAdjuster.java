package com.acme.finance.taxops.taxlot.review;

import java.util.Map;

public record ChannelPendingTaxLotReviewAdjuster(Map<String, Double> factors) implements PendingTaxLotReviewFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PendingTaxLotReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
