package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePoolSlotBudgetRangeRule(double min, double max) implements AdaptivePoolSlotRule {
    @Override
    public List<String> check(AdaptivePoolSlot item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
