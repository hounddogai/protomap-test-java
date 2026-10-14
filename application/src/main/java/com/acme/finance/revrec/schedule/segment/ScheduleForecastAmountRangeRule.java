package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduleForecastAmountRangeRule(double min, double max) implements ScheduleForecastRule {
    @Override
    public List<String> check(ScheduleForecast item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
