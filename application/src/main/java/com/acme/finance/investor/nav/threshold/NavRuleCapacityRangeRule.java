package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public record NavRuleCapacityRangeRule(int min, int max) implements NavRuleRule {
    @Override
    public List<String> check(NavRule item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
