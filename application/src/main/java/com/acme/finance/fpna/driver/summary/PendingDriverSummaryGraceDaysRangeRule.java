package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverSummaryGraceDaysRangeRule(int min, int max) implements PendingDriverSummaryRule {
    @Override
    public List<String> check(PendingDriverSummary item) {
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
