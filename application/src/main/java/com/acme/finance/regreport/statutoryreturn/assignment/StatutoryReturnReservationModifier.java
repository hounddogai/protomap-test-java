package com.acme.finance.regreport.statutoryreturn.assignment;

/** One step of the statutory return reservation calculation. */
public interface StatutoryReturnReservationModifier {
    String describe();

    double adjust(StatutoryReturnReservation item, double value);
}
