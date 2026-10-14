package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceReviewRatioRangeRule(
        double min,
        double max) implements PrimaryStandalonePriceReviewRule {
    @Override
    public List<String> check(PrimaryStandalonePriceReview item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
