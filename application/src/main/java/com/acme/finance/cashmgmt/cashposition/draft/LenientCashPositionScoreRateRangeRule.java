package com.acme.finance.cashmgmt.cashposition.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientCashPositionScoreRateRangeRule(double min, double max) implements LenientCashPositionScoreRule {
    @Override
    public List<String> check(LenientCashPositionScore item) {
        double value = item.getRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
