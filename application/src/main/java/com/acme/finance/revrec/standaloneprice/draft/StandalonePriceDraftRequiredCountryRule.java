package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceDraftRequiredCountryRule(String message) implements StandalonePriceDraftRule {
    @Override
    public List<String> check(StandalonePriceDraft item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
