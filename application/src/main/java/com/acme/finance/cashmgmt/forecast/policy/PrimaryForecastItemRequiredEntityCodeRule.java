package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public record PrimaryForecastItemRequiredEntityCodeRule(String message) implements PrimaryForecastItemRule {
    @Override
    public List<String> check(PrimaryForecastItem item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
