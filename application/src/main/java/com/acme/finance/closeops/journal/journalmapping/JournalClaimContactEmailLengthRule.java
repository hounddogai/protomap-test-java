package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record JournalClaimContactEmailLengthRule(int maxLength) implements JournalClaimRule {
    @Override
    public List<String> check(JournalClaim item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
