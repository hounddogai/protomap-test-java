package com.acme.finance.leasing.amortization.notice;

import java.util.Map;

public record LabelAmortizationAssignmentAdjuster(Map<String, Double> factors) implements AmortizationAssignmentFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AmortizationAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
