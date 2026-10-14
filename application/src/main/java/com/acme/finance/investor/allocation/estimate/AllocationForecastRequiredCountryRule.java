package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationForecastRequiredCountryRule(String message) implements AllocationForecastRule {
    @Override
    public List<String> check(AllocationForecast item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
