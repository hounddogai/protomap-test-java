package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionBudgetContactEmailLengthRule(int maxLength) implements TieredSubmissionBudgetRule {
    @Override
    public List<String> check(TieredSubmissionBudget item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
