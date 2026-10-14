package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceRequestRequiredRegionRule(
        String message) implements PrimaryStandalonePriceRequestRule {
    @Override
    public List<String> check(PrimaryStandalonePriceRequest item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
