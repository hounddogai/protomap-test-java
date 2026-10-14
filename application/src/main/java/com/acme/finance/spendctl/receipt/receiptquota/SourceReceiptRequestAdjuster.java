package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.Map;

public record SourceReceiptRequestAdjuster(Map<String, Double> factors) implements ReceiptRequestFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ReceiptRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
