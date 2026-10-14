package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSegmentQuantityRangeRule(int min, int max) implements PeriodCloseSegmentRule {
    @Override
    public List<String> check(PeriodCloseSegment item) {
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
