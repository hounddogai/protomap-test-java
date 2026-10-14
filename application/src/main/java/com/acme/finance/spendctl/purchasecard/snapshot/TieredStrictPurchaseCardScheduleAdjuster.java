package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;

public record TieredStrictPurchaseCardScheduleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictPurchaseCardSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
