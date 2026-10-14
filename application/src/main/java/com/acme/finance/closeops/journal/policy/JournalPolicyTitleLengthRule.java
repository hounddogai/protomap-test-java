package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record JournalPolicyTitleLengthRule(int maxLength) implements JournalPolicyRule {
    @Override
    public List<String> check(JournalPolicy item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
