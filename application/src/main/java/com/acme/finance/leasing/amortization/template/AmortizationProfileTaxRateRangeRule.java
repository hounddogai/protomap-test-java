package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProfileTaxRateRangeRule(double min, double max) implements AmortizationProfileRule {
    @Override
    public List<String> check(AmortizationProfile item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
