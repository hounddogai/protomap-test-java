package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StandalonePriceScoreCodePrefixRule(String prefix) implements StandalonePriceScoreRule {
    @Override
    public List<String> check(StandalonePriceScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
