package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalCapitalCallReservationCostRangeRule(
        double min,
        double max) implements GlobalCapitalCallReservationRule {
    @Override
    public List<String> check(GlobalCapitalCallReservation item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
