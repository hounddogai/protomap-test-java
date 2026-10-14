package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionBudgetCodeLengthRule(int maxLength) implements PendingSubmissionBudgetRule {
    @Override
    public List<String> check(PendingSubmissionBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
