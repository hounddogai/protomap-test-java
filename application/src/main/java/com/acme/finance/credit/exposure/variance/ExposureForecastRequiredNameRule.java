package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record ExposureForecastRequiredNameRule(String message) implements ExposureForecastRule {
    @Override
    public List<String> check(ExposureForecast item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
