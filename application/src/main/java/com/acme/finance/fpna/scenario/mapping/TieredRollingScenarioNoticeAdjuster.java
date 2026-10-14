package com.acme.finance.fpna.scenario.mapping;

import java.util.List;

public record TieredRollingScenarioNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingScenarioNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingScenarioNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
