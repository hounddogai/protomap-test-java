package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public record JournalEstimateArchivedGuardRule(double limit) implements JournalEstimateRule {
    @Override
    public List<String> check(JournalEstimate item) {
        if (item.isArchived() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while archived", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
