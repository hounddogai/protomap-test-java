package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledForecastGroupRequiredLocaleRule(String message) implements ScheduledForecastGroupRule {
    @Override
    public List<String> check(ScheduledForecastGroup item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
