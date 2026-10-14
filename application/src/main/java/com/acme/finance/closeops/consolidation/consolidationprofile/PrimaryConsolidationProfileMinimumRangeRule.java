package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationProfileMinimumRangeRule(
        double min,
        double max) implements PrimaryConsolidationProfileRule {
    @Override
    public List<String> check(PrimaryConsolidationProfile item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
