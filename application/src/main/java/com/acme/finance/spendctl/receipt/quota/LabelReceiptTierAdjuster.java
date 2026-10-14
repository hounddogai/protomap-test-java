package com.acme.finance.spendctl.receipt.quota;

import java.util.Map;

public record LabelReceiptTierAdjuster(Map<String, Double> factors) implements ReceiptTierFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReceiptTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
