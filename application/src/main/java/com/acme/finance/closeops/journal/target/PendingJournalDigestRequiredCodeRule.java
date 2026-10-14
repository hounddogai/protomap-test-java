package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalDigestRequiredCodeRule(String message) implements PendingJournalDigestRule {
    @Override
    public List<String> check(PendingJournalDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
