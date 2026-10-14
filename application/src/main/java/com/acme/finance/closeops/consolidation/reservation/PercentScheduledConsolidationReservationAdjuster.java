package com.acme.finance.closeops.consolidation.reservation;

public record PercentScheduledConsolidationReservationAdjuster(
        double percent) implements ScheduledConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledConsolidationReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
