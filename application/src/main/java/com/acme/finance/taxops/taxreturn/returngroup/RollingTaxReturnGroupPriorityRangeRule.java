package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RollingTaxReturnGroupPriorityRangeRule(int min, int max) implements RollingTaxReturnGroupRule {
    @Override
    public List<String> check(RollingTaxReturnGroup item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
