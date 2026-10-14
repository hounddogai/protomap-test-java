package com.acme.finance.cashmgmt.sweep.score;

import java.util.ArrayList;
import java.util.List;

public record SweepBudgetCodeLengthRule(int maxLength) implements SweepBudgetRule {
    @Override
    public List<String> check(SweepBudget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
