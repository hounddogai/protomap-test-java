package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record NavSegmentCreatedAtRangeRule(int min, int max) implements NavSegmentRule {
    @Override
    public List<String> check(NavSegment item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
