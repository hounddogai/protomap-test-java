package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledForecastDraftRequiredNameRule(String message) implements ScheduledForecastDraftRule {
    @Override
    public List<String> check(ScheduledForecastDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
