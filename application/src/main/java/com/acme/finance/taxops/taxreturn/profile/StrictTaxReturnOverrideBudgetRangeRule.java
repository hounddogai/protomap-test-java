package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnOverrideBudgetRangeRule(double min, double max) implements StrictTaxReturnOverrideRule {
    @Override
    public List<String> check(StrictTaxReturnOverride item) {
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
