package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalDraftLabelLengthRule(int maxLength) implements JournalDraftRule {
    @Override
    public List<String> check(JournalDraft item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
