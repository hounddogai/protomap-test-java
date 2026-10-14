package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;

public record TieredPurchaseCardAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PurchaseCardAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PurchaseCardAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
