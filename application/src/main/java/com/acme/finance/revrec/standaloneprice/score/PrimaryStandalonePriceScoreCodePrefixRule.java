package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryStandalonePriceScoreCodePrefixRule(String prefix) implements PrimaryStandalonePriceScoreRule {
    @Override
    public List<String> check(PrimaryStandalonePriceScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
