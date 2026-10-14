package com.acme.finance.closeops.accrual.estimate;

import java.util.Map;

public record NameAccrualSegmentAdjuster(Map<String, Double> factors) implements AccrualSegmentModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AccrualSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
