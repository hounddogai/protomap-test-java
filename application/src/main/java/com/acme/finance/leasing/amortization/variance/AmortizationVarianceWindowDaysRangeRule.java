package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public record AmortizationVarianceWindowDaysRangeRule(int min, int max) implements AmortizationVarianceRule {
    @Override
    public List<String> check(AmortizationVariance item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
