package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.Map;

public record LabelPrimaryReceiptScoreAdjuster(Map<String, Double> factors) implements PrimaryReceiptScoreModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PrimaryReceiptScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
