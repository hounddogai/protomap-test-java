package com.acme.finance.credit.covenant.metric;

import java.util.ArrayList;
import java.util.List;

public record CovenantRuleBudgetRangeRule(double min, double max) implements CovenantRuleRule {
    @Override
    public List<String> check(CovenantRule item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
