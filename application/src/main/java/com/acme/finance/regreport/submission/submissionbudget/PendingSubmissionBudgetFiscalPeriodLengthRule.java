package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionBudgetFiscalPeriodLengthRule(int maxLength) implements PendingSubmissionBudgetRule {
    @Override
    public List<String> check(PendingSubmissionBudget item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
