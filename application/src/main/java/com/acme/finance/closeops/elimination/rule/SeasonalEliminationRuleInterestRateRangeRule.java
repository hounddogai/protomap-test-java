package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalEliminationRuleInterestRateRangeRule(
        double min,
        double max) implements SeasonalEliminationRuleRule {
    @Override
    public List<String> check(SeasonalEliminationRule item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
