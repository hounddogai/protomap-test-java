package com.acme.finance.closeops.consolidation.reservation;

public record PercentPrimaryConsolidationReservationAdjuster(
        double percent) implements PrimaryConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryConsolidationReservation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
