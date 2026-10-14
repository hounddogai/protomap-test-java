package com.acme.finance.spendctl.receipt.cycle;

import java.util.Map;

public record LabelDefaultReceiptCycleAdjuster(Map<String, Double> factors) implements DefaultReceiptCycleModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultReceiptCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
