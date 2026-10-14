package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.Map;

public record UnitAmortizationSegmentAdjuster(Map<String, Double> factors) implements AmortizationSegmentModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AmortizationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
