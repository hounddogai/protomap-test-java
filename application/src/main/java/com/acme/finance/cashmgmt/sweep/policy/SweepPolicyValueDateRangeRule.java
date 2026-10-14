package com.acme.finance.cashmgmt.sweep.policy;

import java.util.ArrayList;
import java.util.List;

public record SweepPolicyValueDateRangeRule(int min, int max) implements SweepPolicyRule {
    @Override
    public List<String> check(SweepPolicy item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
