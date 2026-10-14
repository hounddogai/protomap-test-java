package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record FilingReservationMaximumRangeRule(double min, double max) implements FilingReservationRule {
    @Override
    public List<String> check(FilingReservation item) {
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
