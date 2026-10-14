package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBudgetScoreRangeRule(double min, double max) implements TaxReturnBudgetRule {
    @Override
    public List<String> check(TaxReturnBudget item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
