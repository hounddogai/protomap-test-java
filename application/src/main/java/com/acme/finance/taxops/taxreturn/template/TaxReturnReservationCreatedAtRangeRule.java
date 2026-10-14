package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnReservationCreatedAtRangeRule(int min, int max) implements TaxReturnReservationRule {
    @Override
    public List<String> check(TaxReturnReservation item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
