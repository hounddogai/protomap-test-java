package com.acme.finance.fpna.planversion.policy;

import java.util.List;

public record TieredAdaptivePlanVersionRuleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptivePlanVersionRuleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptivePlanVersionRule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
