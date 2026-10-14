package com.acme.finance.fpna.scenario.mapping;

public record MinimumRollingScenarioNoticeAdjuster(double minimum) implements RollingScenarioNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingScenarioNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
