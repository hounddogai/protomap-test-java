package com.acme.finance.cashmgmt.sweep.segment;

import java.util.ArrayList;
import java.util.List;

public record SweepSummarySummaryLengthRule(int maxLength) implements SweepSummaryRule {
    @Override
    public List<String> check(SweepSummary item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
