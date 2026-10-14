package com.acme.finance.fpna.scenario.ledger;

public record PercentManualScenarioScheduleAdjuster(double percent) implements ManualScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualScenarioSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
