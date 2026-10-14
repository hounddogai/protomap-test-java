package com.acme.finance.cashmgmt.sweep.notice;

import java.util.ArrayList;
import java.util.List;

public record SweepNoticeBudgetRangeRule(double min, double max) implements SweepNoticeRule {
    @Override
    public List<String> check(SweepNotice item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
