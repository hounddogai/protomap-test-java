package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNavGroupRevisionRangeRule(int min, int max) implements SeasonalNavGroupRule {
    @Override
    public List<String> check(SeasonalNavGroup item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
