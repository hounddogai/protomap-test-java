package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionBudgetRequiredChecksumRule(String message) implements PendingSubmissionBudgetRule {
    @Override
    public List<String> check(PendingSubmissionBudget item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
