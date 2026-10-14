package com.acme.finance.closeops.consolidation.reservation;

/** One step of the scheduled consolidation reservation calculation. */
public interface ScheduledConsolidationReservationModifier {
    String describe();

    double adjust(ScheduledConsolidationReservation item, double value);
}
