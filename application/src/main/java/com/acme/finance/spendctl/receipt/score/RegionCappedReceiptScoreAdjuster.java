package com.acme.finance.spendctl.receipt.score;

import java.util.Map;

public record RegionCappedReceiptScoreAdjuster(Map<String, Double> factors) implements CappedReceiptScoreAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CappedReceiptScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
