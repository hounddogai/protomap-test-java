package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallReservationMaximumRangeRule(
        double min,
        double max) implements SeasonalCapitalCallReservationRule {
    @Override
    public List<String> check(SeasonalCapitalCallReservation item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
