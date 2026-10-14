package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingScenarioNoticeAdjuster(double step) implements RollingScenarioNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingScenarioNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
