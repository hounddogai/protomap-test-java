package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseBudgetSummaryLengthRule(int maxLength) implements FallbackRightOfUseBudgetRule {
    @Override
    public List<String> check(FallbackRightOfUseBudget item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
