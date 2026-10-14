package com.acme.finance.credit.creditline.assignment;

import java.util.Map;

public record UnitTieredCreditLineAssignmentAdjuster(
        Map<String, Double> factors) implements TieredCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(TieredCreditLineAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
