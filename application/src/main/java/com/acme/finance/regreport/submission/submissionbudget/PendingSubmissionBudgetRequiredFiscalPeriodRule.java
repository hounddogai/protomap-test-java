package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionBudgetRequiredFiscalPeriodRule(String message) implements PendingSubmissionBudgetRule {
    @Override
    public List<String> check(PendingSubmissionBudget item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
