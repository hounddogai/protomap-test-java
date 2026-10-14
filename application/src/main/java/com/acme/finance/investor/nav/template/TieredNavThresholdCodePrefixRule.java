package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredNavThresholdCodePrefixRule(String prefix) implements TieredNavThresholdRule {
    @Override
    public List<String> check(TieredNavThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
