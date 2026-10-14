package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionBudgetRequiredCodeRule(String message) implements SubmissionBudgetRule {
    @Override
    public List<String> check(SubmissionBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
