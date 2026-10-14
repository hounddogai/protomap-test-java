package com.acme.finance.regreport.statutoryreturn.score;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyStatutoryReturnScoreCodePrefixRule(String prefix) implements LegacyStatutoryReturnScoreRule {
    @Override
    public List<String> check(LegacyStatutoryReturnScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
