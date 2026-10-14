package com.acme.finance.cashmgmt.forecast.target;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastTargetRequiredLabelRule(String message) implements RollingForecastTargetRule {
    @Override
    public List<String> check(RollingForecastTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
