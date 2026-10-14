package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingFilingDraftCodePrefixRule(String prefix) implements PendingFilingDraftRule {
    @Override
    public List<String> check(PendingFilingDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
