package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalAdjustmentRequiredTitleRule(String message) implements AdaptiveJournalAdjustmentRule {
    @Override
    public List<String> check(AdaptiveJournalAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
