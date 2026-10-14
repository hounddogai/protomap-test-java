package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionTargetMarginRangeRule(
        double min,
        double max) implements LenientCashPositionTargetRule {
    @Override
    public List<String> check(LenientCashPositionTarget item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
