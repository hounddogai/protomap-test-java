package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedFundReservationCostRangeRule(double min, double max) implements WeightedFundReservationRule {
    @Override
    public List<String> check(WeightedFundReservation item) {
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
