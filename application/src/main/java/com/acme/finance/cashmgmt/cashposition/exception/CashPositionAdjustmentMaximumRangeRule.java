package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAdjustmentMaximumRangeRule(double min, double max) implements CashPositionAdjustmentRule {
    @Override
    public List<String> check(CashPositionAdjustment item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
