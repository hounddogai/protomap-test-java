package com.acme.finance.closeops.periodclose.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyPeriodCloseBatchCodePrefixRule(String prefix) implements LegacyPeriodCloseBatchRule {
    @Override
    public List<String> check(LegacyPeriodCloseBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
