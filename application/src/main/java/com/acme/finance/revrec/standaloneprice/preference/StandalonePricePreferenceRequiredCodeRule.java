package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.List;

public record StandalonePricePreferenceRequiredCodeRule(String message) implements StandalonePricePreferenceRule {
    @Override
    public List<String> check(StandalonePricePreference item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
