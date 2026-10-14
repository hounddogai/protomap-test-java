package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceReviewRateRangeRule(
        double min,
        double max) implements RollingStandalonePriceReviewRule {
    @Override
    public List<String> check(RollingStandalonePriceReview item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
