package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractReservationTenorDaysRangeRule(
        int min,
        int max) implements AdaptiveContractReservationRule {
    @Override
    public List<String> check(AdaptiveContractReservation item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
