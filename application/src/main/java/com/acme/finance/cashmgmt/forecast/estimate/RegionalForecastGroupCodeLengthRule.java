package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;
import java.util.List;

public record RegionalForecastGroupCodeLengthRule(int maxLength) implements RegionalForecastGroupRule {
    @Override
    public List<String> check(RegionalForecastGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
