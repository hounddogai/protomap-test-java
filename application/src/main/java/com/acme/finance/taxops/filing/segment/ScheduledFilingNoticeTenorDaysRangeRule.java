package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingNoticeTenorDaysRangeRule(int min, int max) implements ScheduledFilingNoticeRule {
    @Override
    public List<String> check(ScheduledFilingNotice item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
