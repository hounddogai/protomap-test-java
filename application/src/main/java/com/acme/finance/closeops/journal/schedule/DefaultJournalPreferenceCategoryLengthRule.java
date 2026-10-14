package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultJournalPreferenceCategoryLengthRule(int maxLength) implements DefaultJournalPreferenceRule {
    @Override
    public List<String> check(DefaultJournalPreference item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
