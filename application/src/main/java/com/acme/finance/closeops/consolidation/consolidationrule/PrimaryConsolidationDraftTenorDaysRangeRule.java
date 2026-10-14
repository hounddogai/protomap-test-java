package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationDraftTenorDaysRangeRule(int min, int max) implements PrimaryConsolidationDraftRule {
    @Override
    public List<String> check(PrimaryConsolidationDraft item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
