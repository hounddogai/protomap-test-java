package com.acme.finance.spendctl.receipt.request;

import java.util.List;

public record TieredAdaptiveReceiptRequestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveReceiptRequestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveReceiptRequest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
