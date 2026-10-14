package com.acme.finance.fpna.scenario.template;

public record MinimumScenarioScheduleAdjuster(double minimum) implements ScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScenarioSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
