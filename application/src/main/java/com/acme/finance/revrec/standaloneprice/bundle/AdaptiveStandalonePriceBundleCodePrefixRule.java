package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveStandalonePriceBundleCodePrefixRule(String prefix) implements AdaptiveStandalonePriceBundleRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
