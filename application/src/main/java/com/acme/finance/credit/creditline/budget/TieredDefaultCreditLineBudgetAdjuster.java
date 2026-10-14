package com.acme.finance.credit.creditline.budget;

import java.util.List;

public record TieredDefaultCreditLineBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultCreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultCreditLineBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
