package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record LenientJournalThresholdRequiredExternalRefRule(String message) implements LenientJournalThresholdRule {
    @Override
    public List<String> check(LenientJournalThreshold item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
