package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceScoreRequiredTitleRule(String message) implements StandalonePriceScoreRule {
    @Override
    public List<String> check(StandalonePriceScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
