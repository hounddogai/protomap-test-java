package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduleForecastRequiredCodeRule(String message) implements ScheduleForecastRule {
    @Override
    public List<String> check(ScheduleForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
