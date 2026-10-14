package com.acme.finance.investor.nav.tier;

import java.util.ArrayList;
import java.util.List;

public record NavTierCapacityRangeRule(int min, int max) implements NavTierRule {
    @Override
    public List<String> check(NavTier item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
