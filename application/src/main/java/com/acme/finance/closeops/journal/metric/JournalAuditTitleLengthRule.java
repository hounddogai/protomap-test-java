package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalAuditTitleLengthRule(int maxLength) implements JournalAuditRule {
    @Override
    public List<String> check(JournalAudit item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
