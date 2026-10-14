package com.acme.finance.fpna.planversion.threshold;

import java.util.List;

public record TieredPlanVersionNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PlanVersionNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PlanVersionNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
