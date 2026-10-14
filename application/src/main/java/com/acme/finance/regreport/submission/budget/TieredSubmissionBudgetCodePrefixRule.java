package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredSubmissionBudgetCodePrefixRule(String prefix) implements TieredSubmissionBudgetRule {
    @Override
    public List<String> check(TieredSubmissionBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
