package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScenarioAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
