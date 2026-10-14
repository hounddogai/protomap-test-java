package com.acme.finance.spendctl.receipt.review;

import java.util.Map;

public record UnitReceiptSummaryAdjuster(Map<String, Double> factors) implements ReceiptSummaryAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ReceiptSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
