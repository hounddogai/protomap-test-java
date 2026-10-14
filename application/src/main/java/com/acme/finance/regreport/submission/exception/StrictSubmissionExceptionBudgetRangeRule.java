package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionExceptionBudgetRangeRule(
        double min,
        double max) implements StrictSubmissionExceptionRule {
    @Override
    public List<String> check(StrictSubmissionException item) {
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
