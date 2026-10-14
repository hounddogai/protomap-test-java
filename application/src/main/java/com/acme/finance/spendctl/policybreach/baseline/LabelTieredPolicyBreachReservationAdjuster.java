package com.acme.finance.spendctl.policybreach.baseline;

import java.util.Map;

public record LabelTieredPolicyBreachReservationAdjuster(
        Map<String, Double> factors) implements TieredPolicyBreachReservationStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TieredPolicyBreachReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
