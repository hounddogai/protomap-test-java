package com.acme.finance.investor.nav.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredNavRuleDurationMinutesRangeRule(int min, int max) implements TieredNavRuleRule {
    @Override
    public List<String> check(TieredNavRule item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
