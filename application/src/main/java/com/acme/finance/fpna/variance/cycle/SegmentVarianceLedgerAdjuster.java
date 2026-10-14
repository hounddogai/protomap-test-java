package com.acme.finance.fpna.variance.cycle;

import java.util.Map;

public record SegmentVarianceLedgerAdjuster(Map<String, Double> factors) implements VarianceLedgerAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(VarianceLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
