package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;

public record TieredPurchaseCardWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PurchaseCardWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PurchaseCardWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
