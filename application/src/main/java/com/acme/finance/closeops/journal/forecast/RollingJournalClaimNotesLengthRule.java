package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalClaimNotesLengthRule(int maxLength) implements RollingJournalClaimRule {
    @Override
    public List<String> check(RollingJournalClaim item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
