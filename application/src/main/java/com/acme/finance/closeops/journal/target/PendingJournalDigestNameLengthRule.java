package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalDigestNameLengthRule(int maxLength) implements PendingJournalDigestRule {
    @Override
    public List<String> check(PendingJournalDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
