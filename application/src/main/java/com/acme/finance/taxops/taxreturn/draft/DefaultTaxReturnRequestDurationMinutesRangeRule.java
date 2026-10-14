package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxReturnRequestDurationMinutesRangeRule(int min, int max) implements DefaultTaxReturnRequestRule {
    @Override
    public List<String> check(DefaultTaxReturnRequest item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
