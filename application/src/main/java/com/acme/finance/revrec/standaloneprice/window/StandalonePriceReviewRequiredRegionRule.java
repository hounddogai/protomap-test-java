package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceReviewRequiredRegionRule(String message) implements StandalonePriceReviewRule {
    @Override
    public List<String> check(StandalonePriceReview item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
