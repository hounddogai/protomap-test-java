package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StrictPurchaseCardScheduleWeightRangeRule(
        double min,
        double max) implements StrictPurchaseCardScheduleRule {
    @Override
    public List<String> check(StrictPurchaseCardSchedule item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
