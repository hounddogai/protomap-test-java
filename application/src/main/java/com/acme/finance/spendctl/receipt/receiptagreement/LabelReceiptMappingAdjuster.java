package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.Map;

public record LabelReceiptMappingAdjuster(Map<String, Double> factors) implements ReceiptMappingAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReceiptMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
