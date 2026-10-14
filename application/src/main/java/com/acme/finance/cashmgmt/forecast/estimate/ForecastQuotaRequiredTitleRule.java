package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record ForecastQuotaRequiredTitleRule(String message) implements ForecastQuotaRule {
    @Override
    public List<String> check(ForecastQuota item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
