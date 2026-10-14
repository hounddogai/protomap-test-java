package com.acme.finance.closeops.consolidation.reservation;

public record MinimumPrimaryConsolidationReservationAdjuster(
        double minimum) implements PrimaryConsolidationReservationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryConsolidationReservation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
