package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.ArrayList;
import java.util.List;

public record ManualForecastDraftRequiredNameRule(String message) implements ManualForecastDraftRule {
    @Override
    public List<String> check(ManualForecastDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
