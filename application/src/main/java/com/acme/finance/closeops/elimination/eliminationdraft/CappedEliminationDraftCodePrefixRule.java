package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedEliminationDraftCodePrefixRule(String prefix) implements CappedEliminationDraftRule {
    @Override
    public List<String> check(CappedEliminationDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
