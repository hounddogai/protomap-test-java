package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;

public record TieredLenientLimitBreachEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientLimitBreachEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
