package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalClaimCodeLengthRule(int maxLength) implements PendingJournalClaimRule {
    @Override
    public List<String> check(PendingJournalClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
