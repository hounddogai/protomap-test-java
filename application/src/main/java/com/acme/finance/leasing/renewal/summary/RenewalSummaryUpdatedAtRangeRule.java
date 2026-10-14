package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record RenewalSummaryUpdatedAtRangeRule(int min, int max) implements RenewalSummaryRule {
    @Override
    public List<String> check(RenewalSummary item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
