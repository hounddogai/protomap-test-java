package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalAllocationRatioRangeRule(double min, double max) implements JournalAllocationRule {
    @Override
    public List<String> check(JournalAllocation item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
