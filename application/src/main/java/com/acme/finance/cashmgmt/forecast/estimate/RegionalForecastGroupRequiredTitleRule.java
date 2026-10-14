package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalForecastGroupRequiredTitleRule(String message) implements RegionalForecastGroupRule {
    @Override
    public List<String> check(RegionalForecastGroup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
