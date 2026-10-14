package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingConsolidationDraftCodePrefixRule(String prefix) implements PendingConsolidationDraftRule {
    @Override
    public List<String> check(PendingConsolidationDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
