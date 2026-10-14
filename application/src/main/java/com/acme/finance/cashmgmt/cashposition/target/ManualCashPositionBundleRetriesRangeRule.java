package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public record ManualCashPositionBundleRetriesRangeRule(int min, int max) implements ManualCashPositionBundleRule {
    @Override
    public List<String> check(ManualCashPositionBundle item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
