package com.acme.finance.investor.nav.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackNavRuleWindowDaysRangeRule(int min, int max) implements FallbackNavRuleRule {
    @Override
    public List<String> check(FallbackNavRule item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
