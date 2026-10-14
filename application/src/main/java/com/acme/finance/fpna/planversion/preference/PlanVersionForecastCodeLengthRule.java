package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionForecastCodeLengthRule(int maxLength) implements PlanVersionForecastRule {
    @Override
    public List<String> check(PlanVersionForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
