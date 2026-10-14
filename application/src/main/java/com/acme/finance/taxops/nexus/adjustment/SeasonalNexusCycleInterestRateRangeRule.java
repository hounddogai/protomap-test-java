package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalNexusCycleInterestRateRangeRule(double min, double max) implements SeasonalNexusCycleRule {
    @Override
    public List<String> check(SeasonalNexusCycle item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
