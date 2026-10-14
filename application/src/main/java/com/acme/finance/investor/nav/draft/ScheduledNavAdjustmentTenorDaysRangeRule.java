package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record ScheduledNavAdjustmentTenorDaysRangeRule(int min, int max) implements ScheduledNavAdjustmentRule {
    @Override
    public List<String> check(ScheduledNavAdjustment item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
