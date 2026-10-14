package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPolicyTitleLengthRule(int maxLength) implements WeightedJournalPolicyRule {
    @Override
    public List<String> check(WeightedJournalPolicy item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
