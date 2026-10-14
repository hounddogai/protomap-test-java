package com.acme.finance.credit.creditline.quota;

import java.util.List;

public record TieredCreditLineTargetAdjuster(List<Double> bounds, List<Double> rates) implements CreditLineTargetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
