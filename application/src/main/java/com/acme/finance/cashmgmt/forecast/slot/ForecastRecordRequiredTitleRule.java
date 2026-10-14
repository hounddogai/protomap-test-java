package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record ForecastRecordRequiredTitleRule(String message) implements ForecastRecordRule {
    @Override
    public List<String> check(ForecastRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
