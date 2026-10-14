package com.acme.finance.closeops.periodclose.window;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseAuditGraceDaysRangeRule(int min, int max) implements PeriodCloseAuditRule {
    @Override
    public List<String> check(PeriodCloseAudit item) {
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
