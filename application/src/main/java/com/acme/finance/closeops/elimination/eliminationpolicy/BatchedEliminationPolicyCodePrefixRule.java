package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedEliminationPolicyCodePrefixRule(String prefix) implements BatchedEliminationPolicyRule {
    @Override
    public List<String> check(BatchedEliminationPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
