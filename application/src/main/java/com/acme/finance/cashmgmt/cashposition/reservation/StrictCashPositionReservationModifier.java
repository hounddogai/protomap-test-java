package com.acme.finance.cashmgmt.cashposition.reservation;

/** One step of the strict cash position reservation calculation. */
public interface StrictCashPositionReservationModifier {
    String describe();

    double adjust(StrictCashPositionReservation item, double value);
}
