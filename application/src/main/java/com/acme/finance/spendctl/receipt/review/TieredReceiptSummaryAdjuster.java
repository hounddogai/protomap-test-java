package com.acme.finance.spendctl.receipt.review;

import java.util.List;

public record TieredReceiptSummaryAdjuster(List<Double> bounds, List<Double> rates) implements ReceiptSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReceiptSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
