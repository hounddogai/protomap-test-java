package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictDriverTierCodePrefixRule(String prefix) implements StrictDriverTierRule {
    @Override
    public List<String> check(StrictDriverTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
