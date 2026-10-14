package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;

public record TieredDefaultReceiptCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultReceiptCycleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultReceiptCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
