package com.acme.finance.spendctl.receipt.bundle;

import java.util.Map;

public record LabelReceiptMetricAdjuster(Map<String, Double> factors) implements ReceiptMetricModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReceiptMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
