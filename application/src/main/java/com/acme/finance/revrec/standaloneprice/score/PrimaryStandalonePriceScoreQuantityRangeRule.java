package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceScoreQuantityRangeRule(
        int min,
        int max) implements PrimaryStandalonePriceScoreRule {
    @Override
    public List<String> check(PrimaryStandalonePriceScore item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
