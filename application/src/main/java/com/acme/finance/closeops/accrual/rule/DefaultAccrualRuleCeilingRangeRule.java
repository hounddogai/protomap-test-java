package com.acme.finance.closeops.accrual.rule;

import java.util.ArrayList;
import java.util.List;

public record DefaultAccrualRuleCeilingRangeRule(double min, double max) implements DefaultAccrualRuleRule {
    @Override
    public List<String> check(DefaultAccrualRule item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
