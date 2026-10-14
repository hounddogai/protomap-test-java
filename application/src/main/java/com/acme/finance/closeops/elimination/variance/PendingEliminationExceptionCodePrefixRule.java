package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingEliminationExceptionCodePrefixRule(String prefix) implements PendingEliminationExceptionRule {
    @Override
    public List<String> check(PendingEliminationException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
