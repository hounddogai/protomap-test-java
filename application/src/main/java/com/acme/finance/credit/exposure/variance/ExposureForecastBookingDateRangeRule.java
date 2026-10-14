package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record ExposureForecastBookingDateRangeRule(int min, int max) implements ExposureForecastRule {
    @Override
    public List<String> check(ExposureForecast item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
