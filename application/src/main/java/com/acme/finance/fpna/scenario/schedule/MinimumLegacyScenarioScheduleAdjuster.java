package com.acme.finance.fpna.scenario.schedule;

public record MinimumLegacyScenarioScheduleAdjuster(double minimum) implements LegacyScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyScenarioSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
