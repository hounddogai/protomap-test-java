package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnForecastDiscountRangeRule(
        double min,
        double max) implements StrictStatutoryReturnForecastRule {
    @Override
    public List<String> check(StrictStatutoryReturnForecast item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
