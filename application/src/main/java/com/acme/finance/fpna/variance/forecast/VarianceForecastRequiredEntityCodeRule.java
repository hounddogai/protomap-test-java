package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public record VarianceForecastRequiredEntityCodeRule(String message) implements VarianceForecastRule {
    @Override
    public List<String> check(VarianceForecast item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
