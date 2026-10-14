package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public record BillingSegmentGraceDaysRangeRule(int min, int max) implements BillingSegmentRule {
    @Override
    public List<String> check(BillingSegment item) {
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
