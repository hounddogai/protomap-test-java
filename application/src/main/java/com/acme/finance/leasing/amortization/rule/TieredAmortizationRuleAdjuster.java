package com.acme.finance.leasing.amortization.rule;

import java.util.List;

public record TieredAmortizationRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AmortizationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AmortizationRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
