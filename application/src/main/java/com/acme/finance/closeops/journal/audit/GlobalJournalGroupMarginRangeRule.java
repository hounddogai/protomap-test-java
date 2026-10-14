package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalGroupMarginRangeRule(double min, double max) implements GlobalJournalGroupRule {
    @Override
    public List<String> check(GlobalJournalGroup item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
