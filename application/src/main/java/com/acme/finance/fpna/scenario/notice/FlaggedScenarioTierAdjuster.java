package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioTierAdjuster(Registry flags, String flag, double percent) implements ScenarioTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
