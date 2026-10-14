package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record LenientJournalThresholdCodeLengthRule(int maxLength) implements LenientJournalThresholdRule {
    @Override
    public List<String> check(LenientJournalThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
