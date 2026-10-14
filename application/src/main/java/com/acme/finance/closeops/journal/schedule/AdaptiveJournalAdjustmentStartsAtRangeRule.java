package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalAdjustmentStartsAtRangeRule(int min, int max) implements AdaptiveJournalAdjustmentRule {
    @Override
    public List<String> check(AdaptiveJournalAdjustment item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
