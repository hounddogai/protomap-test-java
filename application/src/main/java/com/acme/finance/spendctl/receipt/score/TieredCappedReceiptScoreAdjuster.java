package com.acme.finance.spendctl.receipt.score;

import java.util.List;

public record TieredCappedReceiptScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedReceiptScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedReceiptScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
