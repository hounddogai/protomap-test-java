package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalHeadcountPlanForecastRequiredCountryRule(
        String message) implements SeasonalHeadcountPlanForecastRule {
    @Override
    public List<String> check(SeasonalHeadcountPlanForecast item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
