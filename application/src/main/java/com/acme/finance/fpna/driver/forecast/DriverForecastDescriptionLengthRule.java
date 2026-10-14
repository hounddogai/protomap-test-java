package com.acme.finance.fpna.driver.forecast;

import java.util.ArrayList;
import java.util.List;

public record DriverForecastDescriptionLengthRule(int maxLength) implements DriverForecastRule {
    @Override
    public List<String> check(DriverForecast item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
