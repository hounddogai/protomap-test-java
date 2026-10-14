package com.acme.finance.fpna.scenario.mapping;

public record CapRollingScenarioNoticeAdjuster(double cap) implements RollingScenarioNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingScenarioNotice item, double value) {
        return Math.min(value, cap);
    }
}
