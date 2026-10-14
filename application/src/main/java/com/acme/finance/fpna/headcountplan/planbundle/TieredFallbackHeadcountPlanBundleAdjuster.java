package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;

public record TieredFallbackHeadcountPlanBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackHeadcountPlanBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
