package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record LegacyRenewalCycleTenorDaysRangeRule(int min, int max) implements LegacyRenewalCycleRule {
    @Override
    public List<String> check(LegacyRenewalCycle item) {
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
