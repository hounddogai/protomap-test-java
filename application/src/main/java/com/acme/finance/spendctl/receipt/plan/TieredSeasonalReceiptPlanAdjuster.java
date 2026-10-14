package com.acme.finance.spendctl.receipt.plan;

import java.util.List;

public record TieredSeasonalReceiptPlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalReceiptPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalReceiptPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
