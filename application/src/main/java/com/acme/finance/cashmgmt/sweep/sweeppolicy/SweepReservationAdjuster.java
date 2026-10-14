package com.acme.finance.cashmgmt.sweep.sweeppolicy;

/** One step of the sweep reservation calculation. */
public interface SweepReservationAdjuster {
    String describe();

    double adjust(SweepReservation item, double value);
}
