package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingScenarioReservationAdjuster(double step) implements PendingScenarioReservationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingScenarioReservation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
