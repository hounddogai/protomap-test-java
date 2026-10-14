package com.acme.finance.cashmgmt.forecast.plan;

import java.util.ArrayList;
import java.util.List;

public record ForecastAllocationCountryLengthRule(int maxLength) implements ForecastAllocationRule {
    @Override
    public List<String> check(ForecastAllocation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
