package com.acme.finance.leasing.amortization.template;

import java.util.Map;

public record LocaleScheduledAmortizationAssignmentAdjuster(
        Map<String, Double> factors) implements ScheduledAmortizationAssignmentModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ScheduledAmortizationAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
