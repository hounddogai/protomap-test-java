package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionBudgetRequiredNameRule(String message) implements TieredSubmissionBudgetRule {
    @Override
    public List<String> check(TieredSubmissionBudget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
