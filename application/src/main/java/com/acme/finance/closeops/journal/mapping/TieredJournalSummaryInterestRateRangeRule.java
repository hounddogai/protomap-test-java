package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredJournalSummaryInterestRateRangeRule(double min, double max) implements TieredJournalSummaryRule {
    @Override
    public List<String> check(TieredJournalSummary item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
