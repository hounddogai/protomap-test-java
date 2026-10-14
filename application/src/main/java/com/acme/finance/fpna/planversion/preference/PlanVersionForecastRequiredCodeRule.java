package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionForecastRequiredCodeRule(String message) implements PlanVersionForecastRule {
    @Override
    public List<String> check(PlanVersionForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
