package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record StrictJournalClaimNameLengthRule(int maxLength) implements StrictJournalClaimRule {
    @Override
    public List<String> check(StrictJournalClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
