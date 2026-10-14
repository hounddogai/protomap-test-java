package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingEntryAmountRangeRule(double min, double max) implements RollingFilingEntryRule {
    @Override
    public List<String> check(RollingFilingEntry item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
