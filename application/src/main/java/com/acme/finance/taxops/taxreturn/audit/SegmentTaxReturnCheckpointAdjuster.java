package com.acme.finance.taxops.taxreturn.audit;

import java.util.Map;

public record SegmentTaxReturnCheckpointAdjuster(Map<String, Double> factors) implements TaxReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(TaxReturnCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
