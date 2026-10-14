package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSlotRequiredCategoryRule(String message) implements StandalonePriceSlotRule {
    @Override
    public List<String> check(StandalonePriceSlot item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
