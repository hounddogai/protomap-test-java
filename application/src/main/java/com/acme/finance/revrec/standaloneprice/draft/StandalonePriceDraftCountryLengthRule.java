package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceDraftCountryLengthRule(int maxLength) implements StandalonePriceDraftRule {
    @Override
    public List<String> check(StandalonePriceDraft item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
