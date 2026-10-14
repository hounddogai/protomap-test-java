package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record JournalSummaryFxRateRangeRule(double min, double max) implements JournalSummaryRule {
    @Override
    public List<String> check(JournalSummary item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
