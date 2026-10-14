package com.acme.finance.fpna.scenario.mapping;

public record PercentRollingScenarioNoticeAdjuster(double percent) implements RollingScenarioNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingScenarioNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
