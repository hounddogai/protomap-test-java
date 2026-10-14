package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingScenarioMilestoneAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingScenarioMilestoneStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingScenarioMilestone item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
