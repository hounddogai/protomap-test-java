package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalThresholdCodeLengthRule(int maxLength) implements RollingJournalThresholdRule {
    @Override
    public List<String> check(RollingJournalThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
