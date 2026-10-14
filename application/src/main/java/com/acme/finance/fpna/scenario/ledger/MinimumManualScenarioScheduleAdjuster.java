package com.acme.finance.fpna.scenario.ledger;

public record MinimumManualScenarioScheduleAdjuster(double minimum) implements ManualScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualScenarioSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
