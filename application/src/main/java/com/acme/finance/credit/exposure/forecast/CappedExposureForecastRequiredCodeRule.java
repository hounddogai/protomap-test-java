package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureForecastRequiredCodeRule(String message) implements CappedExposureForecastRule {
    @Override
    public List<String> check(CappedExposureForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
