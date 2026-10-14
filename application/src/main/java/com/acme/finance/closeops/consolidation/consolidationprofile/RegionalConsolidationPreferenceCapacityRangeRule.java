package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.ArrayList;
import java.util.List;

public record RegionalConsolidationPreferenceCapacityRangeRule(
        int min,
        int max) implements RegionalConsolidationPreferenceRule {
    @Override
    public List<String> check(RegionalConsolidationPreference item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
