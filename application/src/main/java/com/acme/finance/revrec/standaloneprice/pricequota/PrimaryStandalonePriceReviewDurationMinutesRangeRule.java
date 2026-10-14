package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceReviewDurationMinutesRangeRule(
        int min,
        int max) implements PrimaryStandalonePriceReviewRule {
    @Override
    public List<String> check(PrimaryStandalonePriceReview item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
