package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.List;

public record CovenantBaselineAmountRangeRule(double min, double max) implements CovenantBaselineRule {
    @Override
    public List<String> check(CovenantBaseline item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
