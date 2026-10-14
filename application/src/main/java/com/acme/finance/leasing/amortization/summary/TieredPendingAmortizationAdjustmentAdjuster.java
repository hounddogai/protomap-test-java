package com.acme.finance.leasing.amortization.summary;

import java.util.List;

public record TieredPendingAmortizationAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingAmortizationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingAmortizationAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
