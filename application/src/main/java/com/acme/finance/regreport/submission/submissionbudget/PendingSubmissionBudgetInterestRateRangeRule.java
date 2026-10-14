package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionBudgetInterestRateRangeRule(
        double min,
        double max) implements PendingSubmissionBudgetRule {
    @Override
    public List<String> check(PendingSubmissionBudget item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
