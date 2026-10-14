package com.acme.finance.cashmgmt.forecast.draft;

import java.util.ArrayList;
import java.util.List;

public record ForecastGroupDiscountRangeRule(double min, double max) implements ForecastGroupRule {
    @Override
    public List<String> check(ForecastGroup item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
