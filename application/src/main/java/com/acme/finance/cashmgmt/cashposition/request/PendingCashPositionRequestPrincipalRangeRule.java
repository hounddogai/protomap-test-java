package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionRequestPrincipalRangeRule(
        double min,
        double max) implements PendingCashPositionRequestRule {
    @Override
    public List<String> check(PendingCashPositionRequest item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
