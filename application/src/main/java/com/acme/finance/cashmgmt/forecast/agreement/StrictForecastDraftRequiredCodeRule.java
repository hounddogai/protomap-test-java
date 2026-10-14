package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record StrictForecastDraftRequiredCodeRule(String message) implements StrictForecastDraftRule {
    @Override
    public List<String> check(StrictForecastDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
