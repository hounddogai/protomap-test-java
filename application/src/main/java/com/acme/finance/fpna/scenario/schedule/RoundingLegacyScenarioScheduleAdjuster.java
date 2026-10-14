package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyScenarioScheduleAdjuster(double step) implements LegacyScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyScenarioSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
