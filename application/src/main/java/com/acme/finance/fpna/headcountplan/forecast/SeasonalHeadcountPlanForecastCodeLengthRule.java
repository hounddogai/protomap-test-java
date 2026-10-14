package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record SeasonalHeadcountPlanForecastCodeLengthRule(int maxLength) implements SeasonalHeadcountPlanForecastRule {
    @Override
    public List<String> check(SeasonalHeadcountPlanForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
