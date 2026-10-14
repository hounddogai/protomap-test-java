package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record RenewalSegmentWindowDaysRangeRule(int min, int max) implements RenewalSegmentRule {
    @Override
    public List<String> check(RenewalSegment item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
