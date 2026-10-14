package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceReviewInterestRateRangeRule(
        double min,
        double max) implements RollingStandalonePriceReviewRule {
    @Override
    public List<String> check(RollingStandalonePriceReview item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
