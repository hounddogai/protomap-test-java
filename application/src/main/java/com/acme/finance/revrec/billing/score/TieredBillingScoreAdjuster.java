package com.acme.finance.revrec.billing.score;

import java.util.List;

public record TieredBillingScoreAdjuster(List<Double> bounds, List<Double> rates) implements BillingScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
