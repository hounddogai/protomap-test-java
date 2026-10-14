package com.acme.finance.fpna.planversion.ledger;

import java.util.Map;

public record NamePlanVersionPolicyAdjuster(Map<String, Double> factors) implements PlanVersionPolicyAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PlanVersionPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
