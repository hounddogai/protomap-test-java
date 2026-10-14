package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;

public record TieredPlanVersionAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PlanVersionAuditFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
