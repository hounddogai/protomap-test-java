package com.acme.finance.fpna.scenario.recorditem;

public record ScenarioReservationCeilingOffsetAdjuster(double weight) implements ScenarioReservationModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(ScenarioReservation item, double value) {
        return value + item.getCeiling() * weight;
    }
}
