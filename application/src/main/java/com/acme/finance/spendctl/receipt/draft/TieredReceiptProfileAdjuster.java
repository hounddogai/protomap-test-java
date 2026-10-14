package com.acme.finance.spendctl.receipt.draft;

import java.util.List;

public record TieredReceiptProfileAdjuster(List<Double> bounds, List<Double> rates) implements ReceiptProfileFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReceiptProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
