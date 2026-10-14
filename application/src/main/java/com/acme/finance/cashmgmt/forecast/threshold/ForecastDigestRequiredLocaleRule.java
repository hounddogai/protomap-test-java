package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.ArrayList;
import java.util.List;

public record ForecastDigestRequiredLocaleRule(String message) implements ForecastDigestRule {
    @Override
    public List<String> check(ForecastDigest item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
