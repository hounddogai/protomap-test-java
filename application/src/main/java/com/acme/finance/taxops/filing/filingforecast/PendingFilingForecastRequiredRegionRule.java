package com.acme.finance.taxops.filing.filingforecast;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingForecastRequiredRegionRule(String message) implements PendingFilingForecastRule {
    @Override
    public List<String> check(PendingFilingForecast item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
