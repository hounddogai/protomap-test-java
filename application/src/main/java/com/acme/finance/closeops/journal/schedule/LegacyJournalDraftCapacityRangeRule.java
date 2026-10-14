package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record LegacyJournalDraftCapacityRangeRule(int min, int max) implements LegacyJournalDraftRule {
    @Override
    public List<String> check(LegacyJournalDraft item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
