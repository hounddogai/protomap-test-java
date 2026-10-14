package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionBudgetRequiredContactEmailRule(String message) implements TieredSubmissionBudgetRule {
    @Override
    public List<String> check(TieredSubmissionBudget item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
