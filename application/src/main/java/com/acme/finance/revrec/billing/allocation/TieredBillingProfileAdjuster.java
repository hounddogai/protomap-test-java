package com.acme.finance.revrec.billing.allocation;

import java.util.List;

public record TieredBillingProfileAdjuster(List<Double> bounds, List<Double> rates) implements BillingProfileModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
