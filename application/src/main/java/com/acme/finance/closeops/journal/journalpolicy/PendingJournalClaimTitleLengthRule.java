package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalClaimTitleLengthRule(int maxLength) implements PendingJournalClaimRule {
    @Override
    public List<String> check(PendingJournalClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
