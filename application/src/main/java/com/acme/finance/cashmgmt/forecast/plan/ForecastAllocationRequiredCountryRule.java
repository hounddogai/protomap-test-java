package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record ForecastAllocationRequiredCountryRule(String message) implements ForecastAllocationRule {
    @Override
    public List<String> check(ForecastAllocation item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
