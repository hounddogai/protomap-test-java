package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;
import java.util.List;

public record VarianceForecastEntityCodeLengthRule(int maxLength) implements VarianceForecastRule {
    @Override
    public List<String> check(VarianceForecast item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
