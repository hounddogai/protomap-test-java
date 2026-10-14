package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPeriodCloseClaimCostRangeRule(double min, double max) implements ScheduledPeriodCloseClaimRule {
    @Override
    public List<String> check(ScheduledPeriodCloseClaim item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
