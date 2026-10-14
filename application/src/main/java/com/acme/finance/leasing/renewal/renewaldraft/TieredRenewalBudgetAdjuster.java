package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.List;

public record TieredRenewalBudgetAdjuster(List<Double> bounds, List<Double> rates) implements RenewalBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
