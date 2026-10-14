package com.acme.finance.leasing.amortization.template;

import java.util.List;

public record TieredAmortizationProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AmortizationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AmortizationProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
