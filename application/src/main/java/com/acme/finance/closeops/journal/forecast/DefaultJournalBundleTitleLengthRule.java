package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record DefaultJournalBundleTitleLengthRule(int maxLength) implements DefaultJournalBundleRule {
    @Override
    public List<String> check(DefaultJournalBundle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
