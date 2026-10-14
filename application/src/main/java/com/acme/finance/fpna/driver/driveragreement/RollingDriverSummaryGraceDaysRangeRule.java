package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public record RollingDriverSummaryGraceDaysRangeRule(int min, int max) implements RollingDriverSummaryRule {
    @Override
    public List<String> check(RollingDriverSummary item) {
        int value = item.getGraceDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("grace days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
