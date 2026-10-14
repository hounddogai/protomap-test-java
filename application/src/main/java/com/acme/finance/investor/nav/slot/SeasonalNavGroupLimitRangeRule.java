package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNavGroupLimitRangeRule(int min, int max) implements SeasonalNavGroupRule {
    @Override
    public List<String> check(SeasonalNavGroup item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
