package com.acme.finance.credit.creditline.plan;

import java.util.List;

public record TieredCreditLineOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CreditLineOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CreditLineOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
