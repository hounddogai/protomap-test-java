package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.Map;

public record SegmentManualPolicyBreachAdjustmentAdjuster(
        Map<String, Double> factors) implements ManualPolicyBreachAdjustmentStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(ManualPolicyBreachAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
