package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualScenarioScheduleAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualScenarioSchedule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
