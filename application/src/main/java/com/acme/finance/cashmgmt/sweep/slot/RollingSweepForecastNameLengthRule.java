package com.acme.finance.cashmgmt.sweep.slot;

import java.util.ArrayList;
import java.util.List;

public record RollingSweepForecastNameLengthRule(int maxLength) implements RollingSweepForecastRule {
    @Override
    public List<String> check(RollingSweepForecast item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
