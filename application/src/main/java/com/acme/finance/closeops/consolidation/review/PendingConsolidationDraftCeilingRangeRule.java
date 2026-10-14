package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationDraftCeilingRangeRule(
        double min,
        double max) implements PendingConsolidationDraftRule {
    @Override
    public List<String> check(PendingConsolidationDraft item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
