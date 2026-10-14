package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationDraftRateRangeRule(double min, double max) implements PendingConsolidationDraftRule {
    @Override
    public List<String> check(PendingConsolidationDraft item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
