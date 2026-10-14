package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationAdjustmentTaxRateRangeRule(double min, double max) implements AmortizationAdjustmentRule {
    @Override
    public List<String> check(AmortizationAdjustment item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
