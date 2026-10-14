package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachPreferenceStartsAtRangeRule(int min, int max) implements LimitBreachPreferenceRule {
    @Override
    public List<String> check(LimitBreachPreference item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
