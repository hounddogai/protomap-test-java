package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastBatchNameLengthRule(int maxLength) implements AdaptiveForecastBatchRule {
    @Override
    public List<String> check(AdaptiveForecastBatch item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
