package com.acme.finance.cashmgmt.forecast.reservation;

import java.util.ArrayList;
import java.util.List;

public record ForecastTargetRequiredSummaryRule(String message) implements ForecastTargetRule {
    @Override
    public List<String> check(ForecastTarget item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
