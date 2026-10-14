package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public record ForecastSummaryRequiredCostCenterRule(String message) implements ForecastSummaryRule {
    @Override
    public List<String> check(ForecastSummary item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
