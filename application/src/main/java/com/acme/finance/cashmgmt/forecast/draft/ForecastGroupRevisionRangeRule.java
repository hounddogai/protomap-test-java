package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public record ForecastGroupRevisionRangeRule(int min, int max) implements ForecastGroupRule {
    @Override
    public List<String> check(ForecastGroup item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
