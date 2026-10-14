package com.acme.finance.taxops.nexus.metric;

public record CapNexusReservationAdjuster(double cap) implements NexusReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusReservation item, double value) {
        return Math.min(value, cap);
    }
}
