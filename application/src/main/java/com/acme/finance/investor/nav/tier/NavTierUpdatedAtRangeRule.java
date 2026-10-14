package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public record NavTierUpdatedAtRangeRule(int min, int max) implements NavTierRule {
    @Override
    public List<String> check(NavTier item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
