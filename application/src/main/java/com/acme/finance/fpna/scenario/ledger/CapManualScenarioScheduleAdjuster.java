package com.acme.finance.fpna.scenario.ledger;

public record CapManualScenarioScheduleAdjuster(double cap) implements ManualScenarioScheduleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualScenarioSchedule item, double value) {
        return Math.min(value, cap);
    }
}
