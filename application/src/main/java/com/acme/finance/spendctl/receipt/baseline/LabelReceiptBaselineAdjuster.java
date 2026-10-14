package com.acme.finance.spendctl.receipt.baseline;

import java.util.Map;

public record LabelReceiptBaselineAdjuster(Map<String, Double> factors) implements ReceiptBaselineModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReceiptBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
