package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public record GlobalPeriodCloseMappingQuantityRangeRule(int min, int max) implements GlobalPeriodCloseMappingRule {
    @Override
    public List<String> check(GlobalPeriodCloseMapping item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
