package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public record WithholdingReservationLimitRangeRule(int min, int max) implements WithholdingReservationRule {
    @Override
    public List<String> check(WithholdingReservation item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
