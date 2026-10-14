package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record AccrualReservationWeightRangeRule(double min, double max) implements AccrualReservationRule {
    @Override
    public List<String> check(AccrualReservation item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
