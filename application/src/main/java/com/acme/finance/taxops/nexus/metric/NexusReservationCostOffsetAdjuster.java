package com.acme.finance.taxops.nexus.metric;

public record NexusReservationCostOffsetAdjuster(double weight) implements NexusReservationModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(NexusReservation item, double value) {
        return value + item.getCost() * weight;
    }
}
