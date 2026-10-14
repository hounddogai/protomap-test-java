package com.acme.finance.cashmgmt.cashposition.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalCashPositionSnapshotScoreRangeRule(
        double min,
        double max) implements GlobalCashPositionSnapshotRule {
    @Override
    public List<String> check(GlobalCashPositionSnapshot item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
