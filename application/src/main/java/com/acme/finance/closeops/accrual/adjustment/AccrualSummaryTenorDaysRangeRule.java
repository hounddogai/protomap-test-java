package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AccrualSummaryTenorDaysRangeRule(int min, int max) implements AccrualSummaryRule {
    @Override
    public List<String> check(AccrualSummary item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
