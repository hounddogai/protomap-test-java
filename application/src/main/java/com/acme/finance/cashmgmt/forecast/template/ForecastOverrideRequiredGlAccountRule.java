package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ForecastOverrideRequiredGlAccountRule(String message) implements ForecastOverrideRule {
    @Override
    public List<String> check(ForecastOverride item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
