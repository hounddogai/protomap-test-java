package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record PendingCashPositionBundleUpdatedAtRangeRule(int min, int max) implements PendingCashPositionBundleRule {
    @Override
    public List<String> check(PendingCashPositionBundle item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
