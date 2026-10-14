package com.acme.finance.cashmgmt.cashposition.positionrule;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCashPositionRuleScoreRangeRule(double min, double max) implements SeasonalCashPositionRuleRule {
    @Override
    public List<String> check(SeasonalCashPositionRule item) {
        double value = item.getScore();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("score %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("score %s is above %s", value, max));
        }
        return problems;
    }
}
