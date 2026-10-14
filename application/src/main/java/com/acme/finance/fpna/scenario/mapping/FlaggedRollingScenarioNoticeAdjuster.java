package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingScenarioNoticeAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingScenarioNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingScenarioNotice item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
