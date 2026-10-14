package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceBundleRequiredTitleRule(String message) implements StandalonePriceBundleRule {
    @Override
    public List<String> check(StandalonePriceBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
