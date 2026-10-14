package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record StandalonePricePolicyRequiredNameRule(String message) implements StandalonePricePolicyRule {
    @Override
    public List<String> check(StandalonePricePolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
