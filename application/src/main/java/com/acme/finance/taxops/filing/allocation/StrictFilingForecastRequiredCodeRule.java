package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record StrictFilingForecastRequiredCodeRule(String message) implements StrictFilingForecastRule {
    @Override
    public List<String> check(StrictFilingForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
