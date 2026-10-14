package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationProfileFloorValueRangeRule(
        double min,
        double max) implements PrimaryConsolidationProfileRule {
    @Override
    public List<String> check(PrimaryConsolidationProfile item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
