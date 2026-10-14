package com.acme.finance.credit.limitbreach.preference;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachPreferenceCapacityRangeRule(
        int min,
        int max) implements LenientLimitBreachPreferenceRule {
    @Override
    public List<String> check(LenientLimitBreachPreference item) {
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
