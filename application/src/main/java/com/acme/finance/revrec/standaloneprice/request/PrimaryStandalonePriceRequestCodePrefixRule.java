package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryStandalonePriceRequestCodePrefixRule(String prefix) implements PrimaryStandalonePriceRequestRule {
    @Override
    public List<String> check(PrimaryStandalonePriceRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
