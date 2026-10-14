package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceScoreCreatedAtRangeRule(
        int min,
        int max) implements PrimaryStandalonePriceScoreRule {
    @Override
    public List<String> check(PrimaryStandalonePriceScore item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
