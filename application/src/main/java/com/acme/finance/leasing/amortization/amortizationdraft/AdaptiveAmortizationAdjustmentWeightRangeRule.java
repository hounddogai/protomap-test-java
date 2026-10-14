package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAmortizationAdjustmentWeightRangeRule(
        double min,
        double max) implements AdaptiveAmortizationAdjustmentRule {
    @Override
    public List<String> check(AdaptiveAmortizationAdjustment item) {
        double value = item.getWeight();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("weight %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
