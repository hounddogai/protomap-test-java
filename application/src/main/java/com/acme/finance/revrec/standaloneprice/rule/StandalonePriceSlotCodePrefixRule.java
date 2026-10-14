package com.acme.finance.revrec.standaloneprice.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StandalonePriceSlotCodePrefixRule(String prefix) implements StandalonePriceSlotRule {
    @Override
    public List<String> check(StandalonePriceSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
