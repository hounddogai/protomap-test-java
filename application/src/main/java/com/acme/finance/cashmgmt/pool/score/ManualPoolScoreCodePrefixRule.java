package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPoolScoreCodePrefixRule(String prefix) implements ManualPoolScoreRule {
    @Override
    public List<String> check(ManualPoolScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
