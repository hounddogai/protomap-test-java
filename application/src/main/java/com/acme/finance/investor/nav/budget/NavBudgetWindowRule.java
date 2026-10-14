package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavBudgetWindowRule(int maxSpan) implements NavBudgetRule {
    @Override
    public List<String> check(NavBudget item) {
        if (item.getStartsAt() > item.getEndsAt()) {
            return new ArrayList<>(List.of("starts at is after ends at"));
        }
        if (maxSpan > 0 && item.getEndsAt() - item.getStartsAt() > maxSpan) {
            return new ArrayList<>(List.of(String.format("spans more than %s seconds", maxSpan)));
        }
        return new ArrayList<>();
    }
}
