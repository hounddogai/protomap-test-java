package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionScheduleBudgetRangeRule(double min, double max) implements SubmissionScheduleRule {
    @Override
    public List<String> check(SubmissionSchedule item) {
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
