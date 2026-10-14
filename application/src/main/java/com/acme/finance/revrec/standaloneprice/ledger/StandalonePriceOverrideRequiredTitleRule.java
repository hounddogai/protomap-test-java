package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceOverrideRequiredTitleRule(String message) implements StandalonePriceOverrideRule {
    @Override
    public List<String> check(StandalonePriceOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
