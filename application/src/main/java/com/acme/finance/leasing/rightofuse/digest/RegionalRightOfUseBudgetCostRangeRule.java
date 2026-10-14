package com.acme.finance.leasing.rightofuse.digest;

import java.util.ArrayList;
import java.util.List;

public record RegionalRightOfUseBudgetCostRangeRule(double min, double max) implements RegionalRightOfUseBudgetRule {
    @Override
    public List<String> check(RegionalRightOfUseBudget item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
