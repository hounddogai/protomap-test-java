package com.acme.finance.spendctl.receipt.notice;

import java.util.Map;

public record LabelReceiptVarianceAdjuster(Map<String, Double> factors) implements ReceiptVarianceModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReceiptVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
