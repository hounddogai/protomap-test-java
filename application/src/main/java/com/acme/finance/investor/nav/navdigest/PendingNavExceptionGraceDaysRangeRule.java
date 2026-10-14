package com.acme.finance.investor.nav.navdigest;

import java.util.ArrayList;
import java.util.List;

public record PendingNavExceptionGraceDaysRangeRule(int min, int max) implements PendingNavExceptionRule {
    @Override
    public List<String> check(PendingNavException item) {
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
