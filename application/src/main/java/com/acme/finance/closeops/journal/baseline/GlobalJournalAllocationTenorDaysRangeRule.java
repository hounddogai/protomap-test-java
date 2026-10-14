package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalAllocationTenorDaysRangeRule(int min, int max) implements GlobalJournalAllocationRule {
    @Override
    public List<String> check(GlobalJournalAllocation item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
