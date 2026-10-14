package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;

public record AmortizationEstimateAmountRangeRule(double min, double max) implements AmortizationEstimateRule {
    @Override
    public List<String> check(AmortizationEstimate item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
