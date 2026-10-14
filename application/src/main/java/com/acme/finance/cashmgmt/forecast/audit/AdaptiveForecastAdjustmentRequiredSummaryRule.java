package com.acme.finance.cashmgmt.forecast.audit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastAdjustmentRequiredSummaryRule(String message) implements AdaptiveForecastAdjustmentRule {
    @Override
    public List<String> check(AdaptiveForecastAdjustment item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
