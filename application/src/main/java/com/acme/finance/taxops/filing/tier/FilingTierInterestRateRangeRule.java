package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record FilingTierInterestRateRangeRule(double min, double max) implements FilingTierRule {
    @Override
    public List<String> check(FilingTier item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
