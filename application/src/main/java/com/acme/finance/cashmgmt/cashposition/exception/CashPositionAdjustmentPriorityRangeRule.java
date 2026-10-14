package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAdjustmentPriorityRangeRule(int min, int max) implements CashPositionAdjustmentRule {
    @Override
    public List<String> check(CashPositionAdjustment item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
