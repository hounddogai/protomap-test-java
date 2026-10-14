package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record LeaseBatchTenorDaysRangeRule(int min, int max) implements LeaseBatchRule {
    @Override
    public List<String> check(LeaseBatch item) {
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
