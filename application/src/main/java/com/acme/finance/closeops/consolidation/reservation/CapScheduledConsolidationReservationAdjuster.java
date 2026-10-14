package com.acme.finance.closeops.consolidation.reservation;

public record CapScheduledConsolidationReservationAdjuster(
        double cap) implements ScheduledConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledConsolidationReservation item, double value) {
        return Math.min(value, cap);
    }
}
