package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.ArrayList;
import java.util.List;

public record DefaultAmortizationCycleMinimumRangeRule(double min, double max) implements DefaultAmortizationCycleRule {
    @Override
    public List<String> check(DefaultAmortizationCycle item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
