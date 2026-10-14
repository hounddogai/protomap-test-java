package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavBatchBookingDateRangeRule(int min, int max) implements NavBatchRule {
    @Override
    public List<String> check(NavBatch item) {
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
