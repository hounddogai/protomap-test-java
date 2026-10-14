package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record AllocationRulePrincipalRangeRule(double min, double max) implements AllocationRuleRule {
    @Override
    public List<String> check(AllocationRule item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
