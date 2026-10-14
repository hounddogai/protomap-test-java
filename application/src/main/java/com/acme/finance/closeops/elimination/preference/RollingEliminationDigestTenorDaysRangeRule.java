package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;
import java.util.List;

public record RollingEliminationDigestTenorDaysRangeRule(int min, int max) implements RollingEliminationDigestRule {
    @Override
    public List<String> check(RollingEliminationDigest item) {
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
