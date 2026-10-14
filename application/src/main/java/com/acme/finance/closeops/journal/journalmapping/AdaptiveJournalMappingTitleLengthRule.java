package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalMappingTitleLengthRule(int maxLength) implements AdaptiveJournalMappingRule {
    @Override
    public List<String> check(AdaptiveJournalMapping item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
