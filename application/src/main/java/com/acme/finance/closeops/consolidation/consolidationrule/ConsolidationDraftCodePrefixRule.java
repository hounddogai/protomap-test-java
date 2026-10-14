package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ConsolidationDraftCodePrefixRule(String prefix) implements ConsolidationDraftRule {
    @Override
    public List<String> check(ConsolidationDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
