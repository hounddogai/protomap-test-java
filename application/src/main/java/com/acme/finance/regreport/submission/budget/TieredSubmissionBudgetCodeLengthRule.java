package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionBudgetCodeLengthRule(int maxLength) implements TieredSubmissionBudgetRule {
    @Override
    public List<String> check(TieredSubmissionBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
