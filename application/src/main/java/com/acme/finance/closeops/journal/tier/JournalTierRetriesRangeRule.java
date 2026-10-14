package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record JournalTierRetriesRangeRule(int min, int max) implements JournalTierRule {
    @Override
    public List<String> check(JournalTier item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
