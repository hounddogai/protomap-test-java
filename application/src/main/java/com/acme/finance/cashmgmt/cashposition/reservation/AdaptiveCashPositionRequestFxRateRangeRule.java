package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCashPositionRequestFxRateRangeRule(
        double min,
        double max) implements AdaptiveCashPositionRequestRule {
    @Override
    public List<String> check(AdaptiveCashPositionRequest item) {
        double value = item.getFxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("fx rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("fx rate %s is above %s", value, max));
        }
        return problems;
    }
}
