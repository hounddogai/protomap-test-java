package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedScenarioScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements ScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ScenarioSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
