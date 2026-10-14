package com.acme.finance.fpna.scenario.proposal;

import java.util.Map;

public record LabelPendingScenarioReservationAdjuster(
        Map<String, Double> factors) implements PendingScenarioReservationStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PendingScenarioReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
