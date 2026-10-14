package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverWindowBudgetRangeRule(double min, double max) implements TieredDriverWindowRule {
    @Override
    public List<String> check(TieredDriverWindow item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
