package com.acme.finance.revrec.billing.budget;

import java.util.List;

public record TieredBillingBudgetAdjuster(List<Double> bounds, List<Double> rates) implements BillingBudgetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
