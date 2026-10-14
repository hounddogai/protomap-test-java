package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavBudgetFloorValueRangeRule(double min, double max) implements NavBudgetRule {
    @Override
    public List<String> check(NavBudget item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
