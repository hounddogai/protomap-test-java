package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnAdjustmentThresholdRangeRule(
        double min,
        double max) implements RegionalTaxReturnAdjustmentRule {
    @Override
    public List<String> check(RegionalTaxReturnAdjustment item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
