package com.acme.finance.taxops.taxlot.entry;

import java.util.Map;

public record LocalePendingTaxLotSegmentAdjuster(Map<String, Double> factors) implements PendingTaxLotSegmentModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PendingTaxLotSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
