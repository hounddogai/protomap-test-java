package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceMappingCountryLengthRule(int maxLength) implements StandalonePriceMappingRule {
    @Override
    public List<String> check(StandalonePriceMapping item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
