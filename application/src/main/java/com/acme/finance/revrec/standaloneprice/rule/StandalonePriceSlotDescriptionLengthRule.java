package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSlotDescriptionLengthRule(int maxLength) implements StandalonePriceSlotRule {
    @Override
    public List<String> check(StandalonePriceSlot item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
