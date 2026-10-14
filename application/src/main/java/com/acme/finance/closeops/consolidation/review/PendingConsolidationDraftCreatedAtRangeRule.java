package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationDraftCreatedAtRangeRule(int min, int max) implements PendingConsolidationDraftRule {
    @Override
    public List<String> check(PendingConsolidationDraft item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
