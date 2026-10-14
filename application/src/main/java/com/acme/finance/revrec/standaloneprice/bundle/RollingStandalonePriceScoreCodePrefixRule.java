package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingStandalonePriceScoreCodePrefixRule(String prefix) implements RollingStandalonePriceScoreRule {
    @Override
    public List<String> check(RollingStandalonePriceScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
