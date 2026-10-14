package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalClaimRequiredTitleRule(String message) implements PendingJournalClaimRule {
    @Override
    public List<String> check(PendingJournalClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
