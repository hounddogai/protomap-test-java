package com.acme.finance.closeops.consolidation.reservation;

/** One step of the primary consolidation reservation calculation. */
public interface PrimaryConsolidationReservationModifier {
    String describe();

    double adjust(PrimaryConsolidationReservation item, double value);
}
