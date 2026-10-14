package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallForecastBookingDateRangeRule(int min, int max) implements LegacyCapitalCallForecastRule {
    @Override
    public List<String> check(LegacyCapitalCallForecast item) {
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
