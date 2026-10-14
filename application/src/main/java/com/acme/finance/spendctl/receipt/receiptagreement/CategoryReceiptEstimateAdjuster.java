package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.Map;

public record CategoryReceiptEstimateAdjuster(Map<String, Double> factors) implements ReceiptEstimateAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ReceiptEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
