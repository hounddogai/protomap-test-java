package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record JournalDigestCodePrefixRule(String prefix) implements JournalDigestRule {
    @Override
    public List<String> check(JournalDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
