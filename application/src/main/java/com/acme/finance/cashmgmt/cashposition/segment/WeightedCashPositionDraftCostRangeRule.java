package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionDraftCostRangeRule(double min, double max) implements WeightedCashPositionDraftRule {
    @Override
    public List<String> check(WeightedCashPositionDraft item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
