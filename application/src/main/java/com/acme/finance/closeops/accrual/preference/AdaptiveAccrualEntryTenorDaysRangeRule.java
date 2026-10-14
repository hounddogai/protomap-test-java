package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualEntryTenorDaysRangeRule(int min, int max) implements AdaptiveAccrualEntryRule {
    @Override
    public List<String> check(AdaptiveAccrualEntry item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
