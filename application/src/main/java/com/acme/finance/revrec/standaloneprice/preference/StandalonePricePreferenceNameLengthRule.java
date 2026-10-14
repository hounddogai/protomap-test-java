package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.List;

public record StandalonePricePreferenceNameLengthRule(int maxLength) implements StandalonePricePreferenceRule {
    @Override
    public List<String> check(StandalonePricePreference item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
