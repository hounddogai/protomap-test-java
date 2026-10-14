package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingEntryQuantityRangeRule(int min, int max) implements WeightedFilingEntryRule {
    @Override
    public List<String> check(WeightedFilingEntry item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
