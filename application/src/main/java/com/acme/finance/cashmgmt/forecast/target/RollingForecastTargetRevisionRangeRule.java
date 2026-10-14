package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastTargetRevisionRangeRule(int min, int max) implements RollingForecastTargetRule {
    @Override
    public List<String> check(RollingForecastTarget item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
