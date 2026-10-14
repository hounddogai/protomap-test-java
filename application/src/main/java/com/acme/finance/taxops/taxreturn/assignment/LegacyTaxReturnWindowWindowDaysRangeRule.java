package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnWindowWindowDaysRangeRule(int min, int max) implements LegacyTaxReturnWindowRule {
    @Override
    public List<String> check(LegacyTaxReturnWindow item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
