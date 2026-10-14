package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientStandalonePriceSlotCodePrefixRule(String prefix) implements LenientStandalonePriceSlotRule {
    @Override
    public List<String> check(LenientStandalonePriceSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
