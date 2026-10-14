package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceOverrideCategoryLengthRule(int maxLength) implements StandalonePriceOverrideRule {
    @Override
    public List<String> check(StandalonePriceOverride item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
