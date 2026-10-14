package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalBaselineEntityCodeLengthRule(int maxLength) implements PendingJournalBaselineRule {
    @Override
    public List<String> check(PendingJournalBaseline item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
