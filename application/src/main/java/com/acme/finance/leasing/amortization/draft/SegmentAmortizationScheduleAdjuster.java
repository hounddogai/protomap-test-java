package com.acme.finance.leasing.amortization.draft;

import java.util.Map;

public record SegmentAmortizationScheduleAdjuster(Map<String, Double> factors) implements AmortizationScheduleModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AmortizationSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
