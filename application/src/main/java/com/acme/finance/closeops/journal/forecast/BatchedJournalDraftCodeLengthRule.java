package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record BatchedJournalDraftCodeLengthRule(int maxLength) implements BatchedJournalDraftRule {
    @Override
    public List<String> check(BatchedJournalDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
