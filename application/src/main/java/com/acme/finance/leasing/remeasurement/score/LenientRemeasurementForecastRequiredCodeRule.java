package com.acme.finance.leasing.remeasurement.score;

import java.util.ArrayList;
import java.util.List;

public record LenientRemeasurementForecastRequiredCodeRule(String message) implements LenientRemeasurementForecastRule {
    @Override
    public List<String> check(LenientRemeasurementForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
