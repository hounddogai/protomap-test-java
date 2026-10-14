package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public record JournalManifestNameLengthRule(int maxLength) implements JournalManifestRule {
    @Override
    public List<String> check(JournalManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
