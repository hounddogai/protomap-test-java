package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalHeadcountPlanForecastRequiredNameRule(
        String message) implements SeasonalHeadcountPlanForecastRule {
    @Override
    public List<String> check(SeasonalHeadcountPlanForecast item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
