package com.acme.finance.fpna.driver.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultDriverTierCodePrefixRule(String prefix) implements DefaultDriverTierRule {
    @Override
    public List<String> check(DefaultDriverTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
