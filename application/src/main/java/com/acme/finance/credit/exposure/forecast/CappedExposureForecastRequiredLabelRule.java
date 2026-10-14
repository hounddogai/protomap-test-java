package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureForecastRequiredLabelRule(String message) implements CappedExposureForecastRule {
    @Override
    public List<String> check(CappedExposureForecast item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
