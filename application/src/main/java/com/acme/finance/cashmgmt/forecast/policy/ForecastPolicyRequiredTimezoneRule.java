package com.acme.finance.cashmgmt.forecast.policy;

import java.util.ArrayList;
import java.util.List;

public record ForecastPolicyRequiredTimezoneRule(String message) implements ForecastPolicyRule {
    @Override
    public List<String> check(ForecastPolicy item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
