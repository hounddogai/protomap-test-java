package com.acme.finance.taxops.taxlot.rollup;

import java.util.Map;

public record LabelTaxLotSegmentAdjuster(Map<String, Double> factors) implements TaxLotSegmentModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TaxLotSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
