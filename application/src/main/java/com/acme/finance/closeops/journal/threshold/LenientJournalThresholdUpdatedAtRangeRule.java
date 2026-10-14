package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record LenientJournalThresholdUpdatedAtRangeRule(int min, int max) implements LenientJournalThresholdRule {
    @Override
    public List<String> check(LenientJournalThreshold item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
