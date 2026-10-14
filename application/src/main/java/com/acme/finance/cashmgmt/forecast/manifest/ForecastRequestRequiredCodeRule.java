package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record ForecastRequestRequiredCodeRule(String message) implements ForecastRequestRule {
    @Override
    public List<String> check(ForecastRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
