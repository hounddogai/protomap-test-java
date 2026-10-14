package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionTargetRetriesRangeRule(int min, int max) implements LenientCashPositionTargetRule {
    @Override
    public List<String> check(LenientCashPositionTarget item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
