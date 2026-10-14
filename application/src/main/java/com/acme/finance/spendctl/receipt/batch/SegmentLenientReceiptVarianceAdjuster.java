package com.acme.finance.spendctl.receipt.batch;

import java.util.Map;

public record SegmentLenientReceiptVarianceAdjuster(
        Map<String, Double> factors) implements LenientReceiptVarianceAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(LenientReceiptVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
