package com.acme.finance.revrec.billing.cycle;

import java.util.List;

public record TieredBillingCycleAdjuster(List<Double> bounds, List<Double> rates) implements BillingCycleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
