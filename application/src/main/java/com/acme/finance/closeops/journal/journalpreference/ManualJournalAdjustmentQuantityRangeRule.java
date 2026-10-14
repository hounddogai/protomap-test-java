package com.acme.finance.closeops.journal.journalpreference;

import java.util.ArrayList;
import java.util.List;

public record ManualJournalAdjustmentQuantityRangeRule(int min, int max) implements ManualJournalAdjustmentRule {
    @Override
    public List<String> check(ManualJournalAdjustment item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
