package com.acme.finance.fpna.scenario.proposal;

public record PendingScenarioReservationQuantityOffsetAdjuster(
        double weight) implements PendingScenarioReservationStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PendingScenarioReservation item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
