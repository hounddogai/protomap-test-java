package com.acme.finance.fpna.scenario.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveScenarioScheduleAdjuster(double step) implements AdaptiveScenarioScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveScenarioSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
