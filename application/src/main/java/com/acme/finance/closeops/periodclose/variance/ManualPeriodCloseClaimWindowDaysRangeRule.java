package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseClaimWindowDaysRangeRule(int min, int max) implements ManualPeriodCloseClaimRule {
    @Override
    public List<String> check(ManualPeriodCloseClaim item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
