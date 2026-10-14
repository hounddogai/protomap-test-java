package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionRulePrincipalRangeRule(
        double min,
        double max) implements SeasonalCashPositionRuleRule {
    @Override
    public List<String> check(SeasonalCashPositionRule item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
