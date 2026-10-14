package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StatutoryReturnScoreCodePrefixRule(String prefix) implements StatutoryReturnScoreRule {
    @Override
    public List<String> check(StatutoryReturnScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
