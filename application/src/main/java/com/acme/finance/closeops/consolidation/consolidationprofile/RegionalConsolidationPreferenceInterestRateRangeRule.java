package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record RegionalConsolidationPreferenceInterestRateRangeRule(
        double min,
        double max) implements RegionalConsolidationPreferenceRule {
    @Override
    public List<String> check(RegionalConsolidationPreference item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
