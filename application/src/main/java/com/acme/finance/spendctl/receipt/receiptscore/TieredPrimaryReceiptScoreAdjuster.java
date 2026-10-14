package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.List;

public record TieredPrimaryReceiptScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryReceiptScoreModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryReceiptScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
