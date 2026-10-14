package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record RenewalBudgetCreatedAtRangeRule(int min, int max) implements RenewalBudgetRule {
    @Override
    public List<String> check(RenewalBudget item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
