package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionDraftGraceDaysRangeRule(int min, int max) implements WeightedCashPositionDraftRule {
    @Override
    public List<String> check(WeightedCashPositionDraft item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
