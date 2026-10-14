package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationForecastBookingDateRangeRule(int min, int max) implements AllocationForecastRule {
    @Override
    public List<String> check(AllocationForecast item) {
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
