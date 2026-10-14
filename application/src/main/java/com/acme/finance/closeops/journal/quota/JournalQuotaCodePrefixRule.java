package com.acme.finance.closeops.journal.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalQuotaCodePrefixRule(String prefix) implements JournalQuotaRule {
    @Override
    public List<String> check(JournalQuota item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
