package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineProfileBudgetRangeRule(
        double min,
        double max) implements FallbackCreditLineProfileRule {
    @Override
    public List<String> check(FallbackCreditLineProfile item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
