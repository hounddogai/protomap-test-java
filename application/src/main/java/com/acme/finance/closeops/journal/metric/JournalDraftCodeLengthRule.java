package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalDraftCodeLengthRule(int maxLength) implements JournalDraftRule {
    @Override
    public List<String> check(JournalDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
