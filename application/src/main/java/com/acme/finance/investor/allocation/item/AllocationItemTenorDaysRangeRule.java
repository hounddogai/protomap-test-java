package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record AllocationItemTenorDaysRangeRule(int min, int max) implements AllocationItemRule {
    @Override
    public List<String> check(AllocationItem item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
