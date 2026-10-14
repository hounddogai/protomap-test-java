package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public record JournalEstimateRequiredEntityCodeRule(String message) implements JournalEstimateRule {
    @Override
    public List<String> check(JournalEstimate item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
