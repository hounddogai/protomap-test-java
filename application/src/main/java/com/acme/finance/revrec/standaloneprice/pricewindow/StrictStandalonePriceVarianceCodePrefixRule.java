package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictStandalonePriceVarianceCodePrefixRule(String prefix) implements StrictStandalonePriceVarianceRule {
    @Override
    public List<String> check(StrictStandalonePriceVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
