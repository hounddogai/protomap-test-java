package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record BatchedTaxReturnGroupCostRangeRule(double min, double max) implements BatchedTaxReturnGroupRule {
    @Override
    public List<String> check(BatchedTaxReturnGroup item) {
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
