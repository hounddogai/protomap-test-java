package com.acme.finance.credit.exposure.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureForecastCodeLengthRule(int maxLength) implements CappedExposureForecastRule {
    @Override
    public List<String> check(CappedExposureForecast item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
