package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record SeasonalJournalBundleCodeLengthRule(int maxLength) implements SeasonalJournalBundleRule {
    @Override
    public List<String> check(SeasonalJournalBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
