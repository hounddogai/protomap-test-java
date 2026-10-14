package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalThresholdRequiredCodeRule(String message) implements RollingJournalThresholdRule {
    @Override
    public List<String> check(RollingJournalThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
