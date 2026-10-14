package com.acme.finance.revrec.billing.rule;

import java.util.List;

public record TieredBillingRollupAdjuster(List<Double> bounds, List<Double> rates) implements BillingRollupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
