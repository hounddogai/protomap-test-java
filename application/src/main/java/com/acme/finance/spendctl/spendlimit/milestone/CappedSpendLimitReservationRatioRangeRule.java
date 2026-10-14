package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record CappedSpendLimitReservationRatioRangeRule(
        double min,
        double max) implements CappedSpendLimitReservationRule {
    @Override
    public List<String> check(CappedSpendLimitReservation item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
