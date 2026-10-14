package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record TieredDriverBaselineDurationMinutesRangeRule(int min, int max) implements TieredDriverBaselineRule {
    @Override
    public List<String> check(TieredDriverBaseline item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
