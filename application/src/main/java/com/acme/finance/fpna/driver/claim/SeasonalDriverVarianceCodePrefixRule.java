package com.acme.finance.fpna.driver.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SeasonalDriverVarianceCodePrefixRule(String prefix) implements SeasonalDriverVarianceRule {
    @Override
    public List<String> check(SeasonalDriverVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
