package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public record ForecastDraftRequiredLabelRule(String message) implements ForecastDraftRule {
    @Override
    public List<String> check(ForecastDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
