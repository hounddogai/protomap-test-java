package com.acme.finance.spendctl.receipt.baseline;

import java.util.Map;

public record SourceReceiptBatchAdjuster(Map<String, Double> factors) implements ReceiptBatchStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ReceiptBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
