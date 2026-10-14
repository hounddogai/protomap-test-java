package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastDraftRequiredExternalRefRule(String message) implements RollingForecastDraftRule {
    @Override
    public List<String> check(RollingForecastDraft item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
