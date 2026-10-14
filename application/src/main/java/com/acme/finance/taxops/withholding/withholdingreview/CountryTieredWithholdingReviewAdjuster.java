package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.Map;

public record CountryTieredWithholdingReviewAdjuster(
        Map<String, Double> factors) implements TieredWithholdingReviewFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(TieredWithholdingReview item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
