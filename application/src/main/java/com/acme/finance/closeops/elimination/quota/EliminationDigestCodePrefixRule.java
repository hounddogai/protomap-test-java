package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record EliminationDigestCodePrefixRule(String prefix) implements EliminationDigestRule {
    @Override
    public List<String> check(EliminationDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
