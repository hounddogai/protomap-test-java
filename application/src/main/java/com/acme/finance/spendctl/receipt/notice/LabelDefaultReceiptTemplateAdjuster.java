package com.acme.finance.spendctl.receipt.notice;

import java.util.Map;

public record LabelDefaultReceiptTemplateAdjuster(Map<String, Double> factors) implements DefaultReceiptTemplateStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultReceiptTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
