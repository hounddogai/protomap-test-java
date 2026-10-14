package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationExceptionCodePrefixRule(String prefix) implements EliminationExceptionRule {
    @Override
    public List<String> check(EliminationException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
