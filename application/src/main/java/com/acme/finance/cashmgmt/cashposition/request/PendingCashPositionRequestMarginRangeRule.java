package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionRequestMarginRangeRule(
        double min,
        double max) implements PendingCashPositionRequestRule {
    @Override
    public List<String> check(PendingCashPositionRequest item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
