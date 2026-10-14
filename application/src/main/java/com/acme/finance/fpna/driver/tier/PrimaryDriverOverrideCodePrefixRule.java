package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryDriverOverrideCodePrefixRule(String prefix) implements PrimaryDriverOverrideRule {
    @Override
    public List<String> check(PrimaryDriverOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
