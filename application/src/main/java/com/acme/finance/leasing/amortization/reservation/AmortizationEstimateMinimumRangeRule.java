package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record AmortizationEstimateMinimumRangeRule(double min, double max) implements AmortizationEstimateRule {
    @Override
    public List<String> check(AmortizationEstimate item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
