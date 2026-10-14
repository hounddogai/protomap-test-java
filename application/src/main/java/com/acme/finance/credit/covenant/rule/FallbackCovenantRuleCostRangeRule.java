package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRuleCostRangeRule(double min, double max) implements FallbackCovenantRuleRule {
    @Override
    public List<String> check(FallbackCovenantRule item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
